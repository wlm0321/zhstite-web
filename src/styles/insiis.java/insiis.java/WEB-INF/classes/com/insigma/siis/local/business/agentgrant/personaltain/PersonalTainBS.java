/*    */ package WEB.com.insigma.siis.local.business.agentgrant.personaltain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.agentgrant.entity.Df01;
/*    */ import com.insigma.siis.local.business.agentgrant.entity.Df02;
/*    */ import com.insigma.siis.local.business.agentgrant.entity.Df03;
/*    */ import com.insigma.siis.local.business.agentgrant.entity.Df82;
/*    */ import com.insigma.siis.local.business.agentgrant.entity.Df83;
/*    */ import com.insigma.siis.local.business.agentgrant.personaltain.Df03DTO;
/*    */ import com.insigma.siis.local.business.agentgrant.personaltain.PersonalTainDTO;
/*    */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*    */ import com.insigma.siis.local.business.transfer.util.ZJSess;
/*    */ import com.insigma.siis.local.module.agentgrant.personaltain.PersonaltainForm;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class PersonalTainBS
/*    */ {
/*    */   public Long save(PersonaltainForm form) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/* 25 */     CreatOne<Df03DTO> co = new CreatOne();
/* 26 */     List<Df03DTO> li = null;
/*    */     try {
/* 28 */       li = co.JSONCreate1(form.getSaveDate(), Df03DTO.class, "");
/* 29 */     } catch (Exception e) {
/*    */       
/* 31 */       throw new AppException("淇℃伅杞寲閿欒");
/*    */     } 
/* 33 */     for (int i = 0; i < li.size(); i++) {
/* 34 */       Df03 df03 = new Df03();
/*    */       
/* 36 */       CopyIgnoreProperty.copy(li.get(i), df03);
/* 37 */       List<Df01> li_df01 = sess.createQuery("from Df01 where aae100='0' and aac001=" + df03.getAac001()).list();
/* 38 */       for (int j = 0; j < li_df01.size(); j++) {
/* 39 */         ((Df01)li_df01.get(j)).setAae100("1");
/* 40 */         sess.update(li_df01.get(j));
/*    */       } 
/* 42 */       sess.save(df03);
/*    */     } 
/* 44 */     if (li.size() > 0) {
/* 45 */       return ((Df03DTO)li.get(0)).getAaz308();
/*    */     }
/* 47 */     return null;
/*    */   }
/*    */   public void audit(Long aaz308) throws AppException {
/* 50 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 52 */     List<Df02> li_df02 = sess.createQuery(" from Df02 where aaz308=" + aaz308).list();
/*    */     
/* 54 */     String sql = "select df01.*,df03.aaz308,df03.eae034 from df03 df03,df01 df01 where df01.aac001=df03.aac001 and df03.aaz308=" + aaz308;
/* 55 */     Long aae002 = (new SysCal()).getPyym();
/* 56 */     List<PersonalTainDTO> li_dto = new ArrayList<PersonalTainDTO>();
/*    */     try {
/* 58 */       li_dto = (new ZJSess()).sel(PersonalTainDTO.class, sql);
/* 59 */     } catch (Exception e) {
/*    */       
/* 61 */       e.printStackTrace();
/*    */     } 
/* 63 */     for (PersonalTainDTO o : li_dto) {
/* 64 */       Df82 df82 = new Df82();
/* 65 */       CopyIgnoreProperty.copy(o, df82);
/* 66 */       df82.setEaz047(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_eaz047"))));
/* 67 */       df82.setAae002(aae002);
/* 68 */       df82.setEac046(o.getEae034());
/* 69 */       df82.setEae014("1");
/* 70 */       df82.setEaz035(Long.valueOf(0L));
/* 71 */       df82.setEaz070(Long.valueOf(0L));
/* 72 */       df82.setEic013(Double.valueOf(0.0D));
/* 73 */       Df83 df83 = new Df83();
/* 74 */       CopyIgnoreProperty.copy(df82, df83);
/* 75 */       df83.setAaa036(((Df02)li_df02.get(0)).getAaa036());
/* 76 */       df83.setAae019(o.getEae034());
/* 77 */       df83.setEac064(aae002);
/* 78 */       df83.setEaz048(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_eaz048"))));
/* 79 */       sess.save(df82);
/* 80 */       sess.save(df83);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\agentgrant\personaltain\PersonalTainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
