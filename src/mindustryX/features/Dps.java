package mindustryX.features;

import mindustry.content.StatusEffects;
import mindustry.entities.bullet.*;
import mindustry.entities.pattern.*;
import mindustry.world.blocks.defense.turrets.Turret;

public class Dps {
    public static float estimateDps(BulletType type, Turret turret) {
        float sum = -1f;
        if(type instanceof ContinuousBulletType cbt && cbt.continuous){
            sum = cbt.damage / cbt.damageInterval;
        } else if(type instanceof PointLaserBulletType plbt){
            sum = plbt.damage / plbt.damageInterval;
        }

        if(sum <= 0) sum = estimateDpsSrc(type);
        return (type instanceof ContinuousBulletType || type instanceof PointLaserBulletType ? sum : (sum / turret.reload * type.reloadMultiplier)) * 60f * shots(type.shootPattern != null ? type.shootPattern : turret.shoot);
    }

    private static float estimateDpsSrc(BulletType type) {
        if(type.spawnUnit != null){
            return type.spawnUnit.estimateDps();
        }
        if(type.despawnUnit != null){
            return type.despawnUnit.estimateDps();
        }

        float sum = type.damage + type.splashDamage;
        if(type.lightning > 0f){
            sum += type.lightning * type.lightningDamage;
        }
        if(type.fragBullet != null && type.fragBullet != type){
            sum += estimateDpsSrc(type.fragBullet) * type.fragBullets;
        }
        if(type.status != StatusEffects.none){
            sum += (Math.max(0f, type.status.damage * Math.min(1f, type.statusDuration / 60f)) + (type.status.intervalDamageTime <= 0f ? 0f : type.status.intervalDamage * type.status.intervalDamageTime / 60f)) * Math.min(1f, Math.max(0f, type.statusChance));
        }
        for(var other : type.spawnBullets){
            sum += estimateDpsSrc(other);
        }
        if(type.intervalBullet != null){
            sum += Math.max(0f, estimateDpsSrc(type.intervalBullet) * type.intervalBullets / type.intervalDelay);
        }
        return sum;
    }

    private static int shots(ShootPattern pattern) {
        if(pattern instanceof ShootMulti sm){
            int sum = 0;
            for(var dest : sm.dest){
                sum += shots(dest);
            }
            sum *= shots(sm.source);
            return sum;
        }
        return pattern.shots;
    }
}