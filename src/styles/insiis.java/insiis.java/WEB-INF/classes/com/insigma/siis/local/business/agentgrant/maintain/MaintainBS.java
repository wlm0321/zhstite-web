/*    */ package WEB.com.insigma.siis.local.business.agentgrant.maintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.agentgrant.entity.Df02;
/*    */ import com.insigma.siis.local.business.agentgrant.maintain.Df02DTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Aa10;
/*    */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*    */ import com.insigma.siis.local.module.agentgrant.maintain.MaintainForm;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class MaintainBS
/*    */ {
/*    */   public void save(MaintainForm form) throws AppException {
/* 20 */     if (form.getFlag().equals("1")) {
/* 21 */       save1(form);
/*    */     }
/* 23 */     if (form.getFlag().equals("2")) {
/* 24 */       save2(form);
/*    */     }
/* 26 */     if (form.getFlag().equals("3"))
/* 27 */       save3(form); 
/*    */   }
/*    */   
/*    */   public void save1(MaintainForm form) throws AppException {
/* 31 */     HBSession sess = HBUtil.getHBSession();
/* 32 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14925", "1");
/* 33 */     Df02 df02 = new Df02();
/* 34 */     CopyIgnoreProperty.copy(form, df02);
/* 35 */     df02.setAaz308(BusinessLogBS.initializeBusEvent(aaz002, "Df02"));
/* 36 */     df02.setAaz002(aaz002);
/* 37 */     List<Aa10> li_aa10 = sess.createQuery("from Aa10 where aaa100='EAE022F' and aaa102='" + form.getEae022() + "'").list();
/* 38 */     if (li_aa10.size() == 0) {
/* 39 */       Aa10 aa10 = new Aa10();
/* 40 */       aa10.setAaz093(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_aaz093"))));
/* 41 */       aa10.setAaa100("EAE022F");
/* 42 */       aa10.setAaa102(HBUtil.getSequence("SQ_EAE022F"));
/* 43 */       aa10.setAaa103(form.getEae022());
/* 44 */       aa10.setAaa104("1");
/* 45 */       aa10.setAaa105("1");
/* 46 */       aa10.setAae100("1");
/* 47 */       sess.save(aa10);
/* 48 */       df02.setEae022(Long.valueOf(Long.parseLong(aa10.getAaa102())));
/*    */     } 
/* 50 */     SysCal syscal = new SysCal();
/* 51 */     df02.setAae002(syscal.getOpym());
/* 52 */     df02.setEae003("81");
/* 53 */     sess.save(df02);
/*    */   }
/*    */   public void save2(MaintainForm form) throws AppException {
/* 56 */     HBSession sess = HBUtil.getHBSession();
/* 57 */     CreatOne<Df02DTO> co = new CreatOne();
/* 58 */     List<Df02DTO> li = null;
/*    */     try {
/* 60 */       li = co.JSONCreate1(form.getSaveDate(), Df02DTO.class, "");
/* 61 */     } catch (Exception e) {
/*    */       
/* 63 */       throw new AppException("淇℃伅杞寲閿欒");
/*    */     } 
/* 65 */     for (int i = 0; i < li.size(); i++) {
/* 66 */       Df02 df02 = new Df02();
/* 67 */       CopyIgnoreProperty.copy(li.get(i), df02);
/* 68 */       df02.setEae022(Long.valueOf(Long.parseLong(((Df02DTO)li.get(i)).getEae022())));
/* 69 */       sess.update(df02);
/*    */     } 
/*    */   }
/*    */   public void save3(MaintainForm form) throws AppException {
/* 73 */     HBSession sess = HBUtil.getHBSession();
/* 74 */     CreatOne<Df02DTO> co = new CreatOne();
/* 75 */     List<Df02DTO> li = null;
/*    */     try {
/* 77 */       li = co.JSONCreate1(form.getSaveDate(), Df02DTO.class, "");
/* 78 */     } catch (Exception e) {
/*    */       
/* 80 */       throw new AppException("淇℃伅杞寲閿欒");
/*    */     } 
/* 82 */     for (int i = 0; i < li.size(); i++) {
/* 83 */       Df02 df02 = new Df02();
/* 84 */       CopyIgnoreProperty.copy(li.get(i), df02);
/* 85 */       df02.setEae022(Long.valueOf(Long.parseLong(((Df02DTO)li.get(i)).getEae022())));
/* 86 */       sess.delete(df02);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\agentgrant\maintain\MaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
