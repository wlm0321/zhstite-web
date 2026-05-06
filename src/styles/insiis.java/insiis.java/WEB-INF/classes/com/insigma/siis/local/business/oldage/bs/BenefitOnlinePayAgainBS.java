/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.Arith;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitOnlinePayAgainDTO;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BenefitOnlinePayAgainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public BenefitOnlinePayAgainDTO getCheckPerson(Long aac001) throws AppException {
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     Query query = sess.createQuery("from Ic05 a where a.aac001=:aac001 and a.eac044='01' and a.aae140 in ('10','13','11')").setLong("aac001", aac001.longValue());
/* 29 */     List<Ic05> list_ic05 = query.list();
/* 30 */     if (list_ic05.size() < 1) {
/* 31 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勫湪鑱屾浜℃敮浠樿褰曪紒");
/*    */     }
/* 33 */     if (list_ic05.size() > 1) {
/* 34 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉″湪鑱屾浜℃敮浠樿褰曪紒");
/*    */     }
/* 36 */     Ic05 ic05 = list_ic05.get(0);
/* 37 */     if (ic05.getAic249().doubleValue() > 0.0D) {
/* 38 */       throw new AppException("璇ヤ汉鍛樺凡鏀粯涓ц懍璐?" + ic05.getAic249() + "鍏冿紒");
/*    */     }
/* 40 */     if (ic05.getAic250().doubleValue() > 0.0D) {
/* 41 */       throw new AppException("璇ヤ汉鍛樺凡鏀粯鎶氭仱閲?" + ic05.getAic250() + "鍏冿紒");
/*    */     }
/* 43 */     BenefitOnlinePayAgainDTO dto = new BenefitOnlinePayAgainDTO();
/* 44 */     dto.setAaz001(ic05.getAaz001());
/* 45 */     dto.setAae140(ic05.getAae140());
/* 46 */     dto.setAaz159(ic05.getAaz159());
/* 47 */     return dto;
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(BenefitOnlinePayAgainDTO benefitOnlinePayAgainDTO) throws AppException {
/* 52 */     HBSession session = HBUtil.getHBSession();
/*    */     
/* 54 */     Ic05 ic05 = new Ic05();
/* 55 */     CopyEventBeanExtends.copy(benefitOnlinePayAgainDTO, ic05);
/* 56 */     Long aae002 = (new SysCal()).getPyym();
/* 57 */     ic05.setAae002(aae002);
/* 58 */     ic05.setEae009(Long.valueOf(0L));
/*    */     
/* 60 */     ic05.setAae200(Long.valueOf(0L));
/* 61 */     ic05.setAae201(Long.valueOf(0L));
/*    */     
/* 63 */     ic05.setEic014(Double.valueOf(0.0D));
/* 64 */     ic05.setEic005(Double.valueOf(0.0D));
/* 65 */     ic05.setEic006(Double.valueOf(0.0D));
/* 66 */     ic05.setEic007(Double.valueOf(0.0D));
/* 67 */     ic05.setEic008(Double.valueOf(0.0D));
/*    */     
/* 69 */     ic05.setAic281(Long.valueOf(0L));
/* 70 */     ic05.setAic282(Double.valueOf(0.0D));
/* 71 */     ic05.setEic015(Double.valueOf(0.0D));
/*    */     
/* 73 */     ic05.setEac046(Double.valueOf(Arith.add(ic05.getAic249().doubleValue(), ic05.getAic250().doubleValue())));
/* 74 */     session.save(ic05);
/* 75 */     session.flush();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitOnlinePayAgainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
