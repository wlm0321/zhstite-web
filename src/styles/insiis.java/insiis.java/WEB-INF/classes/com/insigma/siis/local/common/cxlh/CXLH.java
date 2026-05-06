/*    */ package WEB.com.insigma.siis.local.common.cxlh;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.GG10;
/*    */ import com.insigma.siis.local.module.Qmcb.cxlh.CxlhForm;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CXLH
/*    */ {
/*    */   public void save(CxlhForm form) throws NumberFormatException, AppException {
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 19 */     String userName = SysUtil.getCacheCurrentUser().getUser().getOperatorname();
/* 20 */     String functionid = form.getFunctionid();
/* 21 */     String modName = form.getModName();
/* 22 */     if (form.getBiaozhi().equals("1") || form.getBiaozhi().equals("2")) {
/* 23 */       GG10 gg10 = new GG10();
/* 24 */       gg10.setAae011(aae011);
/* 25 */       gg10.setUserName(userName);
/* 26 */       gg10.setAac001(form.getAac001_1());
/* 27 */       gg10.setAaz001(form.getAaz001_1());
/* 28 */       gg10.setDescribe(form.getDescribe());
/* 29 */       gg10.setAae036(new Date());
/* 30 */       gg10.setModname(modName);
/* 31 */       gg10.setFunctionid(functionid);
/* 32 */       gg10.setId(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_GG10ID"))));
/* 33 */       sess.save(gg10);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\cxlh\CXLH.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
