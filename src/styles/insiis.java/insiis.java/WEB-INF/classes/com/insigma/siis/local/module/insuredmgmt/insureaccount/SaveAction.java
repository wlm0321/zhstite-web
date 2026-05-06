/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.insureaccount;
/*    */ 
/*    */ import com.insigma.odin.framework.ActionSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBTransaction;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.Ac41DTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.InsureAccountDTO;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.InsureAccountForm;
/*    */ import com.insigma.siis.local.module.insuredmgmt.insureaccount.InsureAccountVS;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import javax.servlet.http.HttpServletRequest;
/*    */ import javax.servlet.http.HttpServletResponse;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ import org.apache.struts.action.ActionForm;
/*    */ import org.apache.struts.action.ActionForward;
/*    */ import org.apache.struts.action.ActionMapping;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class SaveAction
/*    */   extends ActionSupport
/*    */ {
/*    */   public ActionForward save(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request, HttpServletResponse response) throws Exception {
/* 35 */     HBSession sess = HBUtil.getHBSession();
/* 36 */     HBTransaction trans = null;
/*    */     try {
/* 38 */       InsureAccountDTO savedto = new InsureAccountDTO();
/* 39 */       BeanUtil.copyFormBeanToDTO(actionForm, savedto);
/* 40 */       trans = sess.beginTransaction();
/*    */       
/* 42 */       List<Ac41DTO> ac41list = new ArrayList<Ac41DTO>();
/* 43 */       JSONArray jList2 = JSONArray.fromObject(((InsureAccountForm)actionForm).getList2Data());
/* 44 */       for (int i = 0; i < jList2.size(); i++) {
/* 45 */         JSONObject jo = jList2.getJSONObject(i);
/* 46 */         Ac41DTO ac41 = new Ac41DTO();
/* 47 */         ac41.setAaz224(Long.valueOf(jo.getLong("aaz224")));
/* 48 */         ac41.setAae140(jo.getString("aae140"));
/* 49 */         ac41.setEac151(jo.getString("eac151"));
/* 50 */         ac41.setAae003(Long.valueOf(jo.getLong("aae003")));
/* 51 */         ac41list.add(ac41);
/*    */       } 
/* 53 */       savedto.setList2Data(ac41list);
/*    */       
/* 55 */       List<Kc51> kc51Lst = new ArrayList<Kc51>();
/* 56 */       JSONArray jList1 = JSONArray.fromObject(((InsureAccountForm)actionForm).getList1Data());
/* 57 */       if (jList1 != null && !jList1.isEmpty()) {
/* 58 */         for (int j = 0; j < jList1.size(); j++) {
/* 59 */           JSONObject jo = jList1.getJSONObject(j);
/* 60 */           Kc51 kc51 = new Kc51();
/* 61 */           kc51.setEkz004(Long.valueOf(jo.getLong("ekz004")));
/* 62 */           kc51.setEae020(jo.getString("eae020"));
/* 63 */           kc51.setAkc021(jo.getString("akc021"));
/* 64 */           kc51.setAae030(Long.valueOf(jo.getLong("aae030")));
/* 65 */           kc51.setAae031(Long.valueOf(jo.getLong("aae031")));
/* 66 */           kc51.setAae100(jo.getString("aae100"));
/* 67 */           kc51Lst.add(kc51);
/*    */         } 
/*    */       }
/* 70 */       savedto.setList1Data(kc51Lst);
/*    */       
/* 72 */       (new InsureAccountVS()).save(savedto);
/* 73 */       doSuccess(request, "ok", null);
/* 74 */       trans.commit();
/* 75 */     } catch (Exception e) {
/* 76 */       if (trans != null)
/* 77 */         trans.rollback(); 
/* 78 */       doError(request, e);
/*    */     } 
/* 80 */     return ajaxResponse(request, response);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insureaccount\SaveAction.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
