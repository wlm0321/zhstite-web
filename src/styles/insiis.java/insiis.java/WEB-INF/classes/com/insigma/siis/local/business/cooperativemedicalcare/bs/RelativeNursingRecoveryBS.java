/*    */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac75;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac76;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingRecovery.RelativeNursingRecoveryDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ 
/*    */ public class RelativeNursingRecoveryBS
/*    */   extends BSSupport
/*    */ {
/*    */   Ac76 ac76;
/*    */   
/*    */   public void checkdy(Long aac001) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/* 25 */     List<Ac75> ac75list = sess.createQuery("from Ac75 where aac001=" + aac001 + " and aae100='1' " + 
/* 26 */         "and aae016='1' ").list();
/* 27 */     if (ac75list.size() < 1)
/* 28 */       throw new AppException("璇ヤ汉鍛樻湭鍔炵悊杩戜翰灞炴姢鐞嗗緟閬?); 
/* 29 */     if (ac75list.size() > 1) {
/* 30 */       throw new AppException("璇ヤ汉鍛樻湁澶氭潯閲嶅淇℃伅锛岃鑱旂郴绠＄悊鍛?);
/*    */     }
/* 32 */     List<Ac76> ac76list = sess.createQuery("from Ac76 where aac001=" + aac001 + " and aae016='1'").list();
/* 33 */     if (ac76list.size() > 0) {
/* 34 */       throw new AppException("璇ヤ汉鍛樿繎浜插睘寰呴亣宸茬粓姝?);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public Ac75 getdy(Long aac001) throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     List<Ac75> ac75list = sess.createQuery("from Ac75 a where a.aac001=" + aac001 + " " + 
/* 42 */         " and a.aae100='1' and a.aae016='1' ")
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 47 */       .list();
/* 48 */     return ac75list.get(0);
/*    */   }
/*    */   public void save(RelativeNursingRecoveryDTO dto) throws AppException {
/* 51 */     HBSession sess = HBUtil.getHBSession();
/* 52 */     Ac20 ac20 = (Ac20)sess.createQuery("from Ac20 where aac001=" + dto.getAac001() + " and aac031='1' " + 
/* 53 */         " and  aae140='27'").uniqueResult();
/* 54 */     if (ac20 == null) {
/* 55 */       throw new AppException("璇ヤ汉鍛橀暱鎶ら櫓寰呴亣寮傚父");
/*    */     }
/* 57 */     SysCal syscal = new SysCal();
/* 58 */     Ac76 ac76 = new Ac76();
/* 59 */     BeanUtil.propertyCopy(dto, ac76);
/* 60 */     ac76.setAae002(syscal.getPyym());
/* 61 */     ac76.setAaz159(ac20.getAaz159());
/* 62 */     ac76.setEae003("27");
/* 63 */     ac76.setEac059("2702");
/* 64 */     ac76.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 65 */     ac76.setAae036(new Date());
/* 66 */     ac76.setAae016("0");
/* 67 */     ac76.setAaz308(dto.getAaz308());
/* 68 */     sess.save(ac76);
/*    */   }
/*    */   public void load(Long aaz308) throws AppException {
/* 71 */     HBSession sess = HBUtil.getHBSession();
/* 72 */     this.ac76 = (Ac76)sess.load(Ac76.class, aaz308);
/*    */   }
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {
/* 77 */     HBSession sess = HBUtil.getHBSession();
/* 78 */     this.ac76.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 79 */     this.ac76.setAae015(new Date());
/* 80 */     this.ac76.setAae016("1");
/* 81 */     sess.update(this.ac76);
/* 82 */     Ac60 ac60 = new Ac60();
/* 83 */     List<Ac60> ac60list = sess.createQuery("from Ac60 where aac001=" + this.ac76.getAac001() + " and" + 
/* 84 */         " aae116='1' and to_char(sysdate,'yyyymm') between eae007 and nvl(eae008,209912)").list();
/* 85 */     if (ac60list.size() == 1)
/* 86 */     { ac60 = ac60list.get(0); }
/* 87 */     else { if (ac60list.size() > 0) {
/* 88 */         throw new AppException("璇ヤ汉鍛樿繎浜插睘鎶ょ悊寰呴亣澶氭潯");
/*    */       }
/* 90 */       throw new AppException("璇ヤ汉鍛樻湭浜彈杩戜翰灞炴姢鐞嗗緟閬囨垨娌℃湁鏆傚仠寰呴亣"); }
/*    */     
/* 92 */     ac60.setAae116("0");
/* 93 */     sess.update(ac60);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\RelativeNursingRecoveryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
