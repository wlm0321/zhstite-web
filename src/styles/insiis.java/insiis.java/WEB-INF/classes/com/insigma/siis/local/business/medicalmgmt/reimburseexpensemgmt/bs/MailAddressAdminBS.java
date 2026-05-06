/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MailAddressAdminDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class MailAddressAdminBS
/*    */ {
/*    */   public void save(MailAddressAdminDTO dto) throws AppException {
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     if (dto.getAae145() == null || dto.getAae145().equals("")) {
/* 19 */       throw new AppException("璇峰厛閫夋嫨鏀粯鏂瑰紡");
/*    */     }
/* 21 */     if (dto.getEke100() == null || dto.getEke100().equals("")) {
/* 22 */       String sql = "select count(1) from kc54 where aae100='1' and aac001=" + dto.getAac001() + " and aae145=" + dto.getAae145() + " and eaz050='" + dto.getEaz050() + "'";
/* 23 */       if (dto.getEke100() != null && !dto.getEke100().equals("")) {
/* 24 */         sql = String.valueOf(sql) + " and eke100<>" + dto.getEke100();
/*    */       }
/* 26 */       if (dto.getEaz050() != null && !dto.getEaz050().equals("")) {
/* 27 */         sql = String.valueOf(sql) + " and eaz050='" + dto.getEaz050() + "'";
/*    */       }
/* 29 */       String s = sess.createSQLQuery(sql).uniqueResult().toString();
/* 30 */       if (!s.equals("0")) {
/* 31 */         throw new AppException("璇ヤ汉鍛樺凡瀛樺湪鐧昏淇℃伅璇峰厛鍒犻櫎鍘熺邯褰曪紝鍐嶆柊澧?);
/*    */       }
/* 33 */       Kc54 kc54 = new Kc54();
/*    */       
/* 35 */       CopyIgnoreProperty.copy(dto, kc54);
/* 36 */       kc54.setEke100(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKE100"))));
/* 37 */       kc54.setEaz050("2");
/* 38 */       kc54.setAae100("1");
/* 39 */       kc54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 40 */       kc54.setAae036(HBUtil.getSysdate());
/* 41 */       sess.save(kc54);
/*    */     } else {
/* 43 */       Kc54 kc54 = sess.createQuery("from Kc54 where eke100=" + dto.getEke100()).list().get(0);
/* 44 */       CopyIgnoreProperty.copy(dto, kc54);
/* 45 */       kc54.setAae008(dto.getAae008());
/* 46 */       kc54.setAae009(dto.getAae009());
/* 47 */       kc54.setAae010(dto.getAae010());
/* 48 */       kc54.setEaz049(dto.getEaz049());
/*    */       
/* 50 */       kc54.setEac014(dto.getEac014());
/* 51 */       kc54.setEac015(dto.getEac015());
/* 52 */       kc54.setEac016(dto.getEac016());
/* 53 */       kc54.setAae100("1");
/* 54 */       kc54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 55 */       kc54.setAae036(HBUtil.getSysdate());
/* 56 */       sess.update(kc54);
/*    */     } 
/*    */   }
/*    */   public void delKc54(Long eke100) throws AppException {
/* 60 */     HBSession sess = HBUtil.getHBSession();
/* 61 */     Kc54 kc54 = (Kc54)sess.get(Kc54.class, eke100);
/* 62 */     kc54.setAae100("0");
/* 63 */     kc54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 64 */     kc54.setAae036(HBUtil.getSysdate());
/* 65 */     sess.update(kc54);
/*    */   }
/*    */   
/*    */   public void onUpdate(MailAddressAdminDTO dto) throws AppException {
/* 69 */     HBSession sess = HBUtil.getHBSession();
/* 70 */     Kc54 kc54 = sess.createQuery("from Kc54 where eke100=" + dto.getEke100()).list().get(0);
/* 71 */     CopyIgnoreProperty.copy(dto, kc54);
/* 72 */     kc54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 73 */     kc54.setAae036(HBUtil.getSysdate());
/* 74 */     kc54.setEaz050(dto.getEaz005());
/* 75 */     sess.update(kc54);
/*    */   }
/*    */   public boolean repeatUpeat(MailAddressAdminDTO dto) throws AppException {
/* 78 */     HBSession sess = HBUtil.getHBSession();
/* 79 */     Kc54 kc54dto = new Kc54();
/* 80 */     Long aac001 = dto.getAac001();
/* 81 */     Long eke100 = dto.getEke100();
/* 82 */     if (eke100 == null) {
/* 83 */       kc54dto.setEke100(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Eke100"))));
/*    */     }
/*    */     
/* 86 */     String aae061 = dto.getAae061();
/* 87 */     if (aae061.equals("1")) {
/* 88 */       String kc54 = "from Kc54 k where k.aac001=" + aac001 + " and k.eke100!=" + eke100 + " and k.aae061='" + aae061 + "'";
/* 89 */       Query querykc54 = sess.createQuery(kc54);
/* 90 */       List<?> querykd13List = querykc54.list();
/* 91 */       if (querykd13List.size() > 0) {
/* 92 */         return false;
/*    */       }
/* 94 */       return true;
/*    */     } 
/*    */     
/* 97 */     return true;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\MailAddressAdminBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
