/*     */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If01;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If04;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If06;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.rollin.InfoDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.rollin.RollInDto;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RollInBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(RollInDto dto) throws AppException {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*  25 */     SysCal syscal = new SysCal();
/*     */     
/*     */     int i;
/*  28 */     for (i = 0; i < dto.getLists2().size(); i++) {
/*  29 */       InfoDto info = dto.getLists2().get(i);
/*  30 */       Query queryIf06 = sess.createQuery("from If06 where aac001=:aac001 and (ifa050 is null or ifa050!='1') and (ifa052 is null or ifa052!='1') ");
/*  31 */       queryIf06.setLong("aac001", info.getAac001().longValue());
/*  32 */       List<If06> if06Lists = queryIf06.list();
/*  33 */       if (if06Lists.size() == 1) {
/*  34 */         Query queryIf01 = sess.createQuery("from If01 where aac001=:aac001 and ifa051='1' ");
/*  35 */         queryIf01.setLong("aac001", info.getAac001().longValue());
/*  36 */         List<If01> if01Lists = queryIf01.list();
/*  37 */         if (if01Lists.size() == 1) {
/*  38 */           ((If01)if01Lists.get(0)).setIfa051("0");
/*  39 */           ((If06)if06Lists.get(0)).setIfa052("1");
/*  40 */           sess.update(if01Lists.get(0));
/*  41 */           sess.update(if06Lists.get(0));
/*     */         } else {
/*  43 */           throw new AppException("鑾峰彇浜哄憳鐨勭ぞ浼氬寲绠＄悊闀囪閬撲俊鎭嚭閿?);
/*     */         } 
/*     */       } else {
/*  46 */         throw new AppException("鑾峰彇浜哄憳鐨勮浆鍏ヨ浆鍑轰俊鎭嚭閿?);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  51 */     for (i = 0; i < dto.getLists().size(); i++) {
/*  52 */       InfoDto info = dto.getLists().get(i);
/*     */       
/*  54 */       if (!dto.getEab009().equals(info.getEab0092())) {
/*  55 */         throw new AppException("涓嶅厑璁镐慨鏀硅浆鍏ラ晣琛楅亾");
/*     */       }
/*  57 */       Query queryIf06 = sess.createQuery("from If06 where aac001=:aac001 and (ifa050 is null or ifa050!='1') and (ifa052 is null or ifa052!='1') ");
/*  58 */       queryIf06.setLong("aac001", info.getAac001().longValue());
/*  59 */       List<If06> if06Lists = queryIf06.list();
/*  60 */       if (if06Lists.size() == 1) {
/*  61 */         If06 if06 = if06Lists.get(0);
/*     */         
/*  63 */         Query queryIf01 = sess.createQuery("from If01 where aac001=:aac001 and ifa051='1' ");
/*  64 */         queryIf01.setLong("aac001", info.getAac001().longValue());
/*  65 */         List<If01> if01Lists = queryIf01.list();
/*  66 */         if (if01Lists.size() == 1) {
/*  67 */           If01 if01 = if01Lists.get(0);
/*     */           
/*  69 */           if06.setEab030(if01.getEab030());
/*  70 */           if06.setEab030_2(info.getEab0302());
/*  71 */           if06.setIfa050("1");
/*  72 */           sess.update(if06);
/*     */ 
/*     */           
/*  75 */           If04 if04 = new If04();
/*  76 */           Long aaz308 = null;
/*     */           try {
/*  78 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF04");
/*  79 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/*  82 */           if04.setAaz308(aaz308);
/*  83 */           if04.setAac001(info.getAac001());
/*  84 */           if04.setAae002(syscal.getOpym());
/*  85 */           if04.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  86 */           if04.setAae036(HBUtil.getSysdate());
/*     */           
/*  88 */           if04.setEae001("IF01");
/*  89 */           if04.setAae122("EAB009");
/*  90 */           if04.setAae123(if01.getEab009());
/*  91 */           if04.setAae124(info.getEab0092());
/*  92 */           if04.setAae121("鎵€灞為晣琛楅亾");
/*  93 */           if04.setIfa014("杞Щ");
/*  94 */           sess.save(if04);
/*     */           
/*  96 */           if01.setEab009(info.getEab0092());
/*     */           
/*  98 */           if (info.getEab0302() == null || "".equals(info.getEab0302())) {
/*  99 */             throw new AppException("璇疯緭鍏ヨ浆鍏ュ悗鐨勬潙绀惧尯");
/*     */           }
/* 101 */           if (!if01.getEab030().equals(info.getEab0302())) {
/*     */             
/* 103 */             if04 = new If04();
/* 104 */             aaz308 = null;
/*     */             try {
/* 106 */               aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF04");
/* 107 */             } catch (Exception exception) {}
/*     */ 
/*     */             
/* 110 */             if04.setAaz308(aaz308);
/* 111 */             if04.setAac001(info.getAac001());
/* 112 */             if04.setAae002(syscal.getOpym());
/* 113 */             if04.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 114 */             if04.setAae036(HBUtil.getSysdate());
/*     */             
/* 116 */             if04.setEae001("IF01");
/* 117 */             if04.setAae122("EAB030");
/* 118 */             if04.setAae123(if01.getEab030());
/* 119 */             if04.setAae124(info.getEab0302());
/* 120 */             if04.setAae121("鎵€灞炴潙绀惧尯");
/* 121 */             if04.setIfa014("杞Щ");
/* 122 */             sess.save(if04);
/*     */             
/* 124 */             if01.setEab030(info.getEab0302());
/*     */           } 
/* 126 */           if (!if01.getAae006().equals(info.getAae006())) {
/*     */             
/* 128 */             if04 = new If04();
/* 129 */             aaz308 = null;
/*     */             try {
/* 131 */               aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF04");
/* 132 */             } catch (Exception exception) {}
/*     */ 
/*     */             
/* 135 */             if04.setAaz308(aaz308);
/* 136 */             if04.setAac001(info.getAac001());
/* 137 */             if04.setAae002(syscal.getOpym());
/* 138 */             if04.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 139 */             if04.setAae036(HBUtil.getSysdate());
/*     */             
/* 141 */             if04.setEae001("IF01");
/* 142 */             if04.setAae122("AAE006");
/* 143 */             if04.setAae123(if01.getAae006());
/* 144 */             if04.setAae124(info.getAae006());
/* 145 */             if04.setAae121("甯稿勾灞呬綇鍦?);
/* 146 */             if04.setIfa014("杞Щ");
/* 147 */             sess.save(if04);
/*     */             
/* 149 */             if01.setAae006(info.getAae006());
/*     */           } 
/*     */           
/* 152 */           if ((info.getAae005() != null && !"".equals(info.getAae005()) && !"null".equals(info.getAae005()) && !if01.getAae005().equals(info.getAae005())) || (if01.getAae005() == null && info.getAae005() != null && !"".equals(info.getAae005()) && !"null".equals(info.getAae005()))) {
/*     */             
/* 154 */             if04 = new If04();
/* 155 */             aaz308 = null;
/*     */             try {
/* 157 */               aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF04");
/* 158 */             } catch (Exception exception) {}
/*     */ 
/*     */             
/* 161 */             if04.setAaz308(aaz308);
/* 162 */             if04.setAac001(info.getAac001());
/* 163 */             if04.setAae002(syscal.getOpym());
/* 164 */             if04.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 165 */             if04.setAae036(HBUtil.getSysdate());
/*     */             
/* 167 */             if04.setEae001("IF01");
/* 168 */             if04.setAae122("AAE005");
/* 169 */             if04.setAae123(if01.getAae005());
/* 170 */             if04.setAae124(info.getAae005());
/* 171 */             if04.setAae121("鑱旂郴鐢佃瘽");
/* 172 */             if04.setIfa014("杞Щ");
/* 173 */             sess.save(if04);
/*     */             
/* 175 */             if01.setAae005(info.getAae005());
/*     */           } 
/* 177 */           if01.setIfa051("0");
/* 178 */           sess.update(if01);
/*     */         } else {
/* 180 */           throw new AppException("鑾峰彇浜哄憳鐨勭ぞ浼氬寲绠＄悊闀囪閬撲俊鎭嚭閿?);
/*     */         } 
/*     */       } else {
/* 183 */         throw new AppException("鑾峰彇浜哄憳鐨勮浆鍏ヨ浆鍑轰俊鎭嚭閿?);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\RollInBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
