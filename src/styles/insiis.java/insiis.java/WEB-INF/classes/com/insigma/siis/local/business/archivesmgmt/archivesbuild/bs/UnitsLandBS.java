/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsLandDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.common.Tax.TaxParam;
/*     */ import com.insigma.siis.local.common.Tax.TaxService;
/*     */ import com.insigma.siis.local.module.organizationmgmt.insurereg.GetBankInfoDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class UnitsLandBS
/*     */   extends BSSupport
/*     */ {
/*     */   public UnitsLandDTO getUnitsInfos(String aab030) throws AppException {
/*     */     String s;
/*  27 */     TaxParam tp = new TaxParam();
/*  28 */     UnitsLandDTO dto = new UnitsLandDTO();
/*     */     try {
/*  30 */       TaxService tax = new TaxService();
/*  31 */       s = tax.request(tp.getUnitInfo(aab030));
/*  32 */     } catch (Exception e) {
/*  33 */       return dto;
/*     */     } 
/*  35 */     if (s == null || "".equals(s))
/*  36 */       return dto; 
/*  37 */     String[] split = s.split("\\|");
/*  38 */     if (split == null)
/*  39 */       return dto; 
/*  40 */     if ("31".equals(split[1]))
/*  41 */       throw new AppException("璇ョ◣鍙锋湭鍦ㄥ湴绋庨儴闂ㄧ櫥璁帮紒"); 
/*  42 */     if ("35".equals(split[1]))
/*  43 */       throw new AppException("璇ョ◣鍙峰湪鍦扮◣閮ㄩ棬宸叉敞閿€锛?); 
/*  44 */     if ("36".equals(split[1]))
/*  45 */       throw new AppException("璇ョ◣鍙峰湪鍦扮◣閮ㄩ棬涓洪潪姝ｅ父鎴凤紒"); 
/*  46 */     if ("00".equals(split[1])) {
/*  47 */       Object textmsg = HBUtil.getHBSession().createSQLQuery("select t.textmsg from link_tradedata t where t.linkid = " + Long.valueOf(tp.getLinkid())).uniqueResult();
/*  48 */       if (textmsg == null || "".equals(textmsg.toString()))
/*  49 */         throw new AppException("璇ョ◣鍙锋湭鍦ㄥ湴绋庨儴闂ㄧ櫥璁帮紒"); 
/*  50 */       String[] textmsgarray = textmsg.toString().split("\\|");
/*  51 */       dto.setAab004(textmsgarray[0]);
/*  52 */       dto.setAab003(textmsgarray[1]);
/*  53 */       dto.setAae006(textmsgarray[2]);
/*  54 */       dto.setAae005(textmsgarray[3]);
/*  55 */       dto.setAab030(textmsgarray[4]);
/*  56 */       dto.setAab020(textmsgarray[5]);
/*  57 */       dto.setAab021(textmsgarray[6]);
/*  58 */       dto.setAab023(textmsgarray[7]);
/*  59 */       dto.setAab007(textmsgarray[8]);
/*  60 */       dto.setAae046(textmsgarray[9]);
/*  61 */       dto.setAae048(textmsgarray[10]);
/*  62 */       dto.setAae049(textmsgarray[11]);
/*  63 */       dto.setAae051(textmsgarray[12]);
/*  64 */       dto.setAae045(textmsgarray[13]);
/*  65 */       dto.setEab026(textmsgarray[15]);
/*     */     } 
/*  67 */     return dto;
/*     */   }
/*     */   
/*     */   public UnitsLandDTO getBankInfo(UnitsLandDTO dto) throws AppException {
/*  71 */     HBSession sess = HBUtil.getHBSession();
/*  72 */     List<GetBankInfoDTO> lists = new ArrayList<GetBankInfoDTO>();
/*  73 */     StringBuffer sql = new StringBuffer();
/*  74 */     sql.append("select dwmc aae009,khyh aae008,yhzh aae010,dsbm aab030 from taxdb21 where dsbm='" + dto.getAab030() + "' and jsrq=(select max(jsrq) from taxdb21 where dsbm='" + dto.getAab030() + "')");
/*  75 */     CommonQueryBS query = new CommonQueryBS();
/*  76 */     query.setConnection(sess.connection());
/*  77 */     query.setQuerySQL(sql.toString());
/*  78 */     Vector<?> vector = query.query();
/*  79 */     Iterator<?> iterator = vector.iterator();
/*  80 */     if (iterator.hasNext()) {
/*  81 */       while (iterator.hasNext()) {
/*  82 */         HashMap tmp = (HashMap)iterator.next();
/*  83 */         Query queryaa10 = sess.createQuery("from Aa10 where aaa100 = 'AAA082' ");
/*  84 */         List<Aa10> aa10List = queryaa10.list();
/*  85 */         if (aa10List.size() > 0) {
/*  86 */           for (int i = 0; i < aa10List.size(); i++) {
/*  87 */             GetBankInfoDTO getBankInfoDTO = new GetBankInfoDTO();
/*  88 */             CopyIgnoreProperty.copyHashMap(tmp, getBankInfoDTO);
/*  89 */             getBankInfoDTO.setAaa082(((Aa10)aa10List.get(i)).getAaa102());
/*     */             
/*  91 */             lists.add(getBankInfoDTO);
/*     */           } 
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  97 */     dto.setLists(lists);
/*  98 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UnitsLandDTO getUnitsInfosnew(String aab030) throws AppException {
/*     */     String s;
/* 106 */     TaxParam tp = new TaxParam();
/* 107 */     UnitsLandDTO dto = new UnitsLandDTO();
/*     */     try {
/* 109 */       TaxService tax = new TaxService();
/* 110 */       s = tax.request(tp.getUnitInfonew(aab030));
/* 111 */     } catch (Exception e) {
/* 112 */       return dto;
/*     */     } 
/* 114 */     System.out.println(s);
/*     */     
/* 116 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 118 */     StringBuffer sql = new StringBuffer();
/* 119 */     sql.append("select zzjgdm aab003,dwmc aab004,dwdz aae006,lxdh aae005,dsbm aab030,jjxz aab020,lsgx aab021,zgbm aab023,frsfz aae046,frxm aae045,nsrzt  eab026,dwmc aae009,khyh aae008,yhzh aae010,hy hy from taxdb21 where dsbm='" + aab030 + "' and jsrq=(select max(jsrq) from taxdb21 where dsbm='" + aab030 + "')");
/* 120 */     CommonQueryBS query = new CommonQueryBS();
/* 121 */     query.setConnection(sess.connection());
/* 122 */     query.setQuerySQL(sql.toString());
/* 123 */     Vector<?> vector = query.query();
/* 124 */     Iterator<?> iterator = vector.iterator();
/* 125 */     if (iterator.hasNext()) {
/* 126 */       while (iterator.hasNext()) {
/* 127 */         HashMap tmp = (HashMap)iterator.next();
/* 128 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 129 */         if (dto.getEab026().equalsIgnoreCase("4"))
/* 130 */           throw new AppException("璇ョ◣鍙峰湪鍦扮◣閮ㄩ棬宸叉敞閿€锛?); 
/* 131 */         if (dto.getEab026().equalsIgnoreCase("5"))
/* 132 */           throw new AppException("璇ョ◣鍙峰湪鍦扮◣閮ㄩ棬涓洪潪姝ｅ父鎴凤紒"); 
/*     */       } 
/* 134 */       String sql1 = "select * from aa10 where aaa100='AAB022_XL' and aaa103='" + dto.getHy() + "'";
/* 135 */       query.setQuerySQL(sql1);
/* 136 */       Vector<?> vector1 = query.query();
/* 137 */       Iterator<?> it = vector1.iterator();
/* 138 */       if (it.hasNext()) {
/* 139 */         while (it.hasNext()) {
/* 140 */           HashMap tmp = (HashMap)it.next();
/* 141 */           CopyIgnoreProperty.copyHashMap(tmp, dto);
/*     */         } 
/*     */       }
/* 144 */       if (dto.getAaa105() != null && !dto.getAaa105().equals("")) {
/* 145 */         dto.setHy(dto.getAaa105().substring(0, 1));
/*     */       }
/*     */       
/* 148 */       return dto;
/*     */     } 
/* 150 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\UnitsLandBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
