/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.zhanghutiaozheng;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbInfoBackDTO;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.module.oldagemgmt.zhanghutiaozheng.ZhangHTZForm;
/*    */ import com.insigma.siis.local.module.oldagemgmt.zhanghutiaozheng.ZhangHuTiaoZheng;
/*    */ import java.sql.CallableStatement;
/*    */ import java.sql.Connection;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ final class null
/*    */   implements IEventAudit
/*    */ {
/*    */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 52 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/* 53 */     ZhangHTZForm form = (ZhangHTZForm)JSONObject.toBean(JSONObject.fromObject(jsonStr), ZhangHTZForm.class);
/* 54 */     HBSession session = HBUtil.getHBSession();
/* 55 */     Connection connection = session.connection();
/* 56 */     CallableStatement proc = null;
/* 57 */     QmcbInfoBackDTO qbd = new QmcbInfoBackDTO();
/* 58 */     String msg = "";
/*    */     try {
/* 60 */       proc = connection.prepareCall("{ call test_zsy.yldf_55(?,?,?,?,?,?) }");
/* 61 */       proc.setLong(1, form.getAac001().longValue());
/* 62 */       proc.setLong(2, form.getEac038().longValue());
/* 63 */       proc.setString(3, form.getEac040());
/* 64 */       proc.setString(4, form.getSfbf());
/* 65 */       proc.registerOutParameter(5, 4);
/* 66 */       proc.registerOutParameter(6, 12);
/* 67 */       proc.execute();
/* 68 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 69 */       msg = proc.getString(6);
/* 70 */       qbd.setMsg(msg);
/* 71 */       qbd.setRet((String)ret);
/* 72 */     } catch (Exception e) {
/* 73 */       throw new AppException(msg, e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\zhanghutiaozheng\ZhangHuTiaoZheng$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
