/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaoresignmonthreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.ChengxiangjubaoBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.entity.Icnd;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.IcncDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoResignMonthRegBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.chengxiangjubao.Icn8DTO;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.jubaoresignmonthreg.JubaoResignMonthRegDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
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
/*    */ public class JubaoResignMonthRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Icn8DTO> geticn8(Long aac001) throws AppException {
/* 29 */     ChengxiangjubaoBS cxjb = new ChengxiangjubaoBS();
/* 30 */     return cxjb.geticn8(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<IcncDTO> geticnc(Long aac001) throws AppException {
/* 39 */     JubaoResignMonthRegBS bs = new JubaoResignMonthRegBS();
/* 40 */     return bs.geticnc(aac001);
/*    */   }
/*    */   
/*    */   public void save(JubaoResignMonthRegDTO dto) throws AppException {
/* 44 */     JSONArray jList = JSONArray.fromObject(dto.getListData());
/* 45 */     List<IcncDTO> list = new ArrayList<IcncDTO>();
/* 46 */     for (int i = 0; i < jList.size(); i++) {
/* 47 */       JSONObject jObj = jList.getJSONObject(i);
/* 48 */       Long aae007 = Long.valueOf(jObj.getLong("aae007"));
/* 49 */       Long aae008 = Long.valueOf(jObj.getLong("aae008"));
/* 50 */       Long aae009 = Long.valueOf(jObj.getLong("aae009"));
/* 51 */       String enc001 = jObj.getString("enc001");
/* 52 */       String aab301 = jObj.getString("aab301");
/* 53 */       String eab009 = jObj.getString("eab009");
/* 54 */       String eab030 = jObj.getString("eab030");
/* 55 */       String aac020 = jObj.getString("aac020");
/* 56 */       IcncDTO icncdto = new IcncDTO();
/* 57 */       icncdto.setAac001(dto.getAac001());
/* 58 */       icncdto.setAae007(aae007);
/* 59 */       icncdto.setAae008(aae008);
/* 60 */       icncdto.setAae009(aae009);
/* 61 */       icncdto.setEnc001(enc001);
/* 62 */       icncdto.setAab301(aab301);
/* 63 */       icncdto.setEab009(eab009);
/* 64 */       icncdto.setEab030(eab030);
/* 65 */       icncdto.setAac020(aac020);
/* 66 */       list.add(icncdto);
/*    */     } 
/* 68 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20032", "1");
/* 69 */     JubaoResignMonthRegBS bs = new JubaoResignMonthRegBS();
/*    */     
/* 71 */     bs.delete(dto.getAac001());
/* 72 */     bs.setList(list);
/* 73 */     bs.setAac001(dto.getAac001());
/* 74 */     Icnd icnd = new Icnd();
/* 75 */     icnd.setAaa121("T20032");
/* 76 */     icnd.setAac001(dto.getAac001());
/* 77 */     icnd.setAaz002(aaz002);
/* 78 */     icnd.setEnc110(dto.getEnc110());
/* 79 */     icnd.save();
/* 80 */     if (dto.getFlag() != null && dto.getFlag().equals("1")) {
/* 81 */       bs.save1(aaz002);
/*    */     } else {
/* 83 */       bs.save(aaz002);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaoresignmonthreg\JubaoResignMonthRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
