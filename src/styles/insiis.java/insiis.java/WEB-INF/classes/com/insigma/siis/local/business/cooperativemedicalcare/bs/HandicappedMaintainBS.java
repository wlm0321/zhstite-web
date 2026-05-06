/*    */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.handicappedmaintain.HandicappedMaintainDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class HandicappedMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(HandicappedMaintainDTO dto) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     Query queryAcn2 = sess.createQuery("from Acn2 where aac001=:aac001");
/* 22 */     queryAcn2.setLong("aac001", dto.getAac001().longValue());
/* 23 */     List<Acn2> acn2List = queryAcn2.list();
/* 24 */     if (acn2List.size() > 0) {
/* 25 */       Acn2 acn2 = acn2List.get(0);
/* 26 */       if ("02".equals(dto.getEac1342().trim())) {
/* 27 */         if (!"02".equals(acn2.getEac134())) {
/* 28 */           acn2.setEac134(dto.getEac1342());
/* 29 */           sess.update(acn2);
/*    */           
/* 31 */           Query queryAc20 = sess.createQuery("from Ac20 where aae140='25' and aac001=:aac001");
/* 32 */           queryAc20.setLong("aac001", dto.getAac001().longValue());
/* 33 */           List<Ac20> ac20List = queryAc20.list();
/* 34 */           if (ac20List.size() > 0) {
/* 35 */             Ac20 ac20 = ac20List.get(0);
/* 36 */             ac20.setAaz289(Long.valueOf(2504L));
/* 37 */             sess.update(ac20);
/*    */           } else {
/* 39 */             throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰鍖荤枟鍙備繚淇℃伅");
/*    */           } 
/*    */         } else {
/* 42 */           throw new AppException("璇ヤ汉鍛樺師鏉ュ氨鏄畫鐤句汉浜哄憳锛屼笉闇€瑕佷慨鏀?);
/*    */         }
/*    */       
/* 45 */       } else if ("01".equals(dto.getEac1342().trim())) {
/*    */         
/* 47 */         if (acn2.getEac134() != null && "02".equals(acn2.getEac134().trim())) {
/* 48 */           acn2.setEac134(dto.getEac1342().trim());
/* 49 */           sess.update(acn2);
/*    */           
/* 51 */           Query queryAc20 = sess.createQuery("from Ac20 where aae140='25' and aac001=:aac001");
/* 52 */           queryAc20.setLong("aac001", dto.getAac001().longValue());
/* 53 */           List<Ac20> ac20List = queryAc20.list();
/* 54 */           if (ac20List.size() > 0) {
/* 55 */             Ac20 ac20 = ac20List.get(0);
/*    */             
/* 57 */             if ((acn2.getEac133() != null && "01".equals(acn2.getEac133().trim())) || (acn2.getEac133() != null && "02".equals(acn2.getEac133().trim())) || (acn2.getEac133() != null && "04".equals(acn2.getEac133().trim())) || (acn2.getEac166() != null && "02".equals(acn2.getEac166().trim()))) {
/* 58 */               ac20.setAaz289(Long.valueOf(2504L));
/*    */             }
/* 60 */             if (acn2.getEac133() != null && "03".equals(acn2.getEac133().trim())) {
/* 61 */               ac20.setAaz289(Long.valueOf(2505L));
/*    */             }
/* 63 */             if ((acn2.getEac133() == null || "".equals(acn2.getEac133().trim())) && (acn2.getEac166() == null || "01".equals(acn2.getEac166().trim()) || "".equals(acn2.getEac166().trim()))) {
/* 64 */               Query queryAb02 = sess.createQuery("from Ab02 where aae140='25' and aaz001=:aaz001");
/* 65 */               queryAb02.setLong("aaz001", ac20.getAaz001().longValue());
/* 66 */               List<Ab02> ab02List = queryAb02.list();
/* 67 */               if (ab02List.size() > 0) {
/* 68 */                 ac20.setAaz289(((Ab02)ab02List.get(0)).getAaz289());
/*    */               } else {
/* 70 */                 throw new AppException("璇ュ崟浣嶅弬淇濅俊鎭湁璇?);
/*    */               } 
/*    */             } 
/*    */             
/* 74 */             sess.update(ac20);
/*    */           } else {
/* 76 */             throw new AppException("娌℃湁璇ヤ汉鍛樼殑鍩烘湰鍖荤枟鍙備繚淇℃伅");
/*    */           }
/*    */         
/* 79 */         } else if (acn2.getEac134() == null || "".equals(acn2.getEac134().trim())) {
/* 80 */           acn2.setEac134(dto.getEac1342().trim());
/* 81 */           sess.update(acn2);
/*    */         } else {
/* 83 */           throw new AppException("璇ヤ汉鍛樺師鏉ュ氨涓嶆槸娈嬬柧浜轰汉鍛橈紝涓嶉渶瑕佷慨鏀?);
/*    */         } 
/*    */       } else {
/*    */         
/* 87 */         throw new AppException("娈嬬柧浜哄睘鎬ч敊璇?);
/*    */       } 
/*    */     } else {
/* 90 */       throw new AppException("璇ヤ汉鍛樻病鏈夊熀鏈尰鐤椾俊鎭?);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\HandicappedMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
