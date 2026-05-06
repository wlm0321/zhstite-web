/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.accoutmgmt.accountld.AccountldDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AccountldBS
/*     */ {
/*     */   public List<AccountldDTO> checkpeople(Long aac001) throws AppException {
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*  28 */     Query query = sess.createQuery("from Ac01 i where i.aac001=:aac001  ");
/*  29 */     query.setLong("aac001", aac001.longValue());
/*  30 */     List<AccountldDTO> ac01List = query.list();
/*  31 */     return ac01List;
/*     */   }
/*     */   
/*     */   public List<AccountldDTO> checkAccount(List<AccountldDTO> items) throws AppException {
/*  35 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  36 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  37 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  38 */     StringBuffer error = new StringBuffer();
/*  39 */     SysCal syscal = new SysCal();
/*  40 */     List<AccountldDTO> batchList = new ArrayList<AccountldDTO>();
/*  41 */     JSONArray ac01List = JSONArray.fromObject(items);
/*  42 */     for (int i = 0; i < ac01List.size(); i++) {
/*  43 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  44 */       boolean checked = jObj.getBoolean("check");
/*  45 */       if (checked) {
/*  46 */         AccountldDTO dto = new AccountldDTO();
/*  47 */         Long aac001 = null;
/*     */         
/*  49 */         if (jObj.containsKey("aac003"))
/*  50 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/*  54 */           if (jObj.containsKey("aae135"))
/*  55 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */             
/*  59 */             String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/*  60 */             if (aae135.equalsIgnoreCase("Error"))
/*  61 */             { error.append("韬唤璇佹牸寮忎笉瀵?");
/*     */               
/*  63 */               dto.setCwxx(error.toString());
/*  64 */               batchList.add(dto); }
/*     */             else
/*     */             
/*  67 */             { dto.setAae135(aae135);
/*     */               
/*  69 */               List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/*  70 */               if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0)
/*     */               
/*  72 */               { dto.setCwxx("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/*  73 */                 batchList.add(dto); }
/*     */               
/*  75 */               else if (ac01Lst.size() > 1)
/*     */               
/*  77 */               { dto.setCwxx("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/*  78 */                 batchList.add(dto);
/*     */                  }
/*     */               
/*  81 */               else if (!dto.getAac003().equals(((Ac01)ac01Lst.get(0)).getAac003()))
/*     */               
/*  83 */               { dto.setCwxx("鏁版嵁搴撲腑鐨勫悕瀛椾负" + ((Ac01)ac01Lst.get(0)).getAac003() + "涓庡鍏ョ殑鍚嶅瓧瀵逛笉涓?");
/*  84 */                 batchList.add(dto); }
/*     */               else
/*     */               
/*  87 */               { aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/*     */ 
/*     */                 
/*  90 */                 dto.setAac001(aac001);
/*  91 */                 batchList.add(dto); }  }  } else { break; }  } else { break; }
/*     */       
/*     */       } 
/*  94 */     }  return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void update(AccountldDTO dto) throws AppException {
/*  99 */     JSONArray list = JSONArray.fromObject(dto.getGridList());
/* 100 */     for (int i = 0; i < list.size(); i++) {
/* 101 */       JSONObject jo = list.getJSONObject(i);
/* 102 */       boolean bool = jo.getBoolean("check");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(AccountldDTO dto) throws AppException {
/* 109 */     JSONArray list = JSONArray.fromObject(dto.getGridList());
/* 110 */     for (int i = 0; i < list.size(); i++) {
/* 111 */       JSONObject jo = list.getJSONObject(i);
/* 112 */       boolean bool = jo.getBoolean("check");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\AccountldBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
