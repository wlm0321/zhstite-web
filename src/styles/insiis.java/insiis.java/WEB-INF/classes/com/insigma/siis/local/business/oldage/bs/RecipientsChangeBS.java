/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*    */ import com.insigma.siis.local.module.oldagemgmt.recipientChange.RecipientChangeDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RecipientsChangeBS
/*    */ {
/*    */   public RecipientChangeDTO getInformation(Long aac001) throws AppException {
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     Query query = sess.createQuery("select b from Ic05 a,Ac72 b where a.aae140='10' and a.aaz308=b.aaz308 and a.aac001=" + aac001 + " order by a.aae002 desc");
/* 23 */     List<Ac72> list = query.list();
/* 24 */     if (list.size() > 0) {
/*    */       
/* 26 */       RecipientChangeDTO dto = new RecipientChangeDTO();
/* 27 */       CopyIgnoreProperty.copy(list.get(0), dto);
/* 28 */       return dto;
/*    */     } 
/*    */ 
/*    */     
/* 32 */     throw new AppException("璇ヤ汉鍛樻湭鍔炵悊閫€浼戝緟閬囩粓姝㈡敮浠橈紒");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(RecipientChangeDTO dto) {
/* 39 */     HBSession sess = HBUtil.getHBSession();
/* 40 */     Query query = sess.createQuery("from Ic05 a where a.aae140='10' and a.aac001=" + dto.getAac001() + " order by a.aae002 desc");
/* 41 */     List<Ic05> list = query.list();
/* 42 */     Long aaz308 = ((Ic05)list.get(0)).getAaz308();
/* 43 */     Ic05 ic05 = (Ic05)sess.get(Ic05.class, aaz308);
/* 44 */     ic05.setAae005(dto.getAae005());
/* 45 */     ic05.setAae008(dto.getAae008());
/* 46 */     ic05.setAae009(dto.getAae009());
/* 47 */     ic05.setAae010(dto.getAae010());
/* 48 */     ic05.setEac014(dto.getEac014());
/* 49 */     ic05.setEac015(dto.getEac015());
/* 50 */     ic05.setEac016(dto.getEac016());
/* 51 */     ic05.setEaz049(dto.getEaz049());
/* 52 */     ic05.setAae133(dto.getAae133());
/* 53 */     ic05.setAae136(dto.getAae136());
/* 54 */     sess.update(ic05);
/*    */     
/* 56 */     Ac72 ac72 = (Ac72)sess.get(Ac72.class, aaz308);
/* 57 */     ac72.setAae145(dto.getAae145().toString());
/* 58 */     ac72.setAae005(dto.getAae005());
/* 59 */     ac72.setAae008(dto.getAae008());
/* 60 */     ac72.setAae009(dto.getAae009());
/* 61 */     ac72.setAae010(dto.getAae010());
/* 62 */     ac72.setEac014(dto.getEac014());
/* 63 */     ac72.setEac015(dto.getEac015());
/* 64 */     ac72.setEac016(dto.getEac016());
/* 65 */     ac72.setEaz049(dto.getEaz049());
/* 66 */     ac72.setAae133(dto.getAae133());
/* 67 */     ac72.setAae136(dto.getAae136());
/* 68 */     sess.update(ac72);
/*    */     
/* 70 */     List<Ad11> list_ad11 = sess.createQuery("from Ad11 a where a.aaa121='I10009' and a.aac001=:aac001")
/* 71 */       .setLong("aac001", dto.getAac001().longValue()).list();
/* 72 */     if (list_ad11.size() > 0) {
/*    */       
/* 74 */       Ad11 ad11 = list_ad11.get(0);
/* 75 */       ad11.setAae145(dto.getAae145().toString());
/* 76 */       ad11.setAae008(dto.getAae008());
/* 77 */       ad11.setAae009(dto.getAae009());
/* 78 */       ad11.setAae010(dto.getAae010());
/* 79 */       ad11.setAae136(dto.getAae136());
/* 80 */       sess.update(ad11);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\RecipientsChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
