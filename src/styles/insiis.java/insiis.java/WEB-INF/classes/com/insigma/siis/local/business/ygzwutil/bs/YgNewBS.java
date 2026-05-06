/*     */ package WEB.com.insigma.siis.local.business.ygzwutil.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ygsj;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgzwDTO;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgzwUtilNew;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class YgNewBS
/*     */ {
/*     */   public String shenbao(YgDTO ygdto) throws Exception {
/*  41 */     YgzwUtilNew yt = new YgzwUtilNew();
/*  42 */     YgzwDTO ygzw = new YgzwDTO();
/*  43 */     ygzw.setAaa121(ygdto.getAaa121());
/*  44 */     ygzw.setAac001(ygdto.getAac001());
/*  45 */     ygzw.setAaz001(ygdto.getAaz001());
/*  46 */     ygzw.setBlhj("鐢宠");
/*  47 */     ygzw.setPhaseCode("01");
/*  48 */     ygzw.setFunctionid(ygdto.getFunctionid());
/*  49 */     ygzw.setSyncStatus(ygdto.getSyncStatus());
/*  50 */     ygzw.setSystemid(ygdto.getSystemid());
/*  51 */     ygzw.setFromdata(ygdto.getFromdata());
/*  52 */     ygzw.setEae024(ygdto.getEae024());
/*  53 */     ygzw.setDataversion(ygdto.getDataversion());
/*  54 */     ygzw.setInfotype(ygdto.getInfotype());
/*  55 */     ygzw.setYg001(ygdto.getYg001());
/*  56 */     return yt.ygzwtrade(ygzw);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String shouli(YgDTO ygdto) throws Exception {
/*  71 */     YgzwUtilNew yt = new YgzwUtilNew();
/*  72 */     YgzwDTO ygzw = new YgzwDTO();
/*  73 */     ygzw.setAaa121(ygdto.getAaa121());
/*  74 */     ygzw.setAac001(ygdto.getAac001());
/*  75 */     ygzw.setAaz001(ygdto.getAaz001());
/*  76 */     ygzw.setBlhj("鍙楃悊");
/*  77 */     ygzw.setPhaseCode("02");
/*  78 */     ygzw.setFunctionid(ygdto.getFunctionid());
/*  79 */     ygzw.setSyncStatus(ygdto.getSyncStatus());
/*  80 */     ygzw.setSystemid(ygdto.getSystemid());
/*  81 */     ygzw.setFromdata(ygdto.getFromdata());
/*  82 */     ygzw.setEae024(ygdto.getEae024());
/*  83 */     ygzw.setDataversion(ygdto.getDataversion());
/*  84 */     return yt.ygzwtrade(ygzw);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String banli(YgDTO ygdto) throws Exception {
/*  99 */     YgzwUtilNew yt = new YgzwUtilNew();
/* 100 */     YgzwDTO ygzw = new YgzwDTO();
/* 101 */     ygzw.setAaa121(ygdto.getAaa121());
/* 102 */     ygzw.setAac001(ygdto.getAac001());
/* 103 */     ygzw.setAaz001(ygdto.getAaz001());
/* 104 */     ygzw.setBlhj("瀹℃牳");
/* 105 */     ygzw.setPhaseCode("03");
/* 106 */     ygzw.setFunctionid(ygdto.getFunctionid());
/* 107 */     ygzw.setSyncStatus(ygdto.getSyncStatus());
/* 108 */     ygzw.setSystemid(ygdto.getSystemid());
/* 109 */     ygzw.setFromdata(ygdto.getFromdata());
/* 110 */     ygzw.setEae024(ygdto.getEae024());
/* 111 */     ygzw.setDataversion(ygdto.getDataversion());
/* 112 */     return yt.ygzwtrade(ygzw);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String banjie(YgDTO ygdto) throws Exception {
/* 127 */     YgzwUtilNew yt = new YgzwUtilNew();
/* 128 */     YgzwDTO ygzw = new YgzwDTO();
/* 129 */     ygzw.setAaa121(ygdto.getAaa121());
/* 130 */     ygzw.setAac001(ygdto.getAac001());
/* 131 */     ygzw.setAaz001(ygdto.getAaz001());
/* 132 */     ygzw.setBlhj("鍔炵粨");
/* 133 */     ygzw.setPhaseCode("04");
/* 134 */     ygzw.setFunctionid(ygdto.getFunctionid());
/* 135 */     ygzw.setSyncStatus(ygdto.getSyncStatus());
/* 136 */     ygzw.setSystemid(ygdto.getSystemid());
/* 137 */     ygzw.setFromdata(ygdto.getFromdata());
/* 138 */     ygzw.setEae024(ygdto.getEae024());
/* 139 */     ygzw.setDataversion(ygdto.getDataversion());
/* 140 */     return yt.ygzwtrade(ygzw);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String songda(YgDTO ygdto) throws Exception {
/* 155 */     YgzwUtilNew yt = new YgzwUtilNew();
/* 156 */     YgzwDTO ygzw = new YgzwDTO();
/* 157 */     ygzw.setAaa121(ygdto.getAaa121());
/* 158 */     ygzw.setAac001(ygdto.getAac001());
/* 159 */     ygzw.setAaz001(ygdto.getAaz001());
/* 160 */     ygzw.setBlhj("閫佽揪");
/* 161 */     ygzw.setPhaseCode("05");
/* 162 */     ygzw.setFunctionid(ygdto.getFunctionid());
/* 163 */     ygzw.setSyncStatus(ygdto.getSyncStatus());
/* 164 */     ygzw.setSystemid(ygdto.getSystemid());
/* 165 */     ygzw.setFromdata(ygdto.getFromdata());
/* 166 */     ygzw.setEae024(ygdto.getEae024());
/* 167 */     ygzw.setDataversion(ygdto.getDataversion());
/* 168 */     return yt.ygzwtrade(ygzw);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(YgDTO dto) throws AppException {
/* 175 */     HBSession session = HBUtil.getHBSession();
/* 176 */     Long yg001 = Long.valueOf(HBUtil.getSequence("SQ_YG001"));
/* 177 */     Ygsj ygsj = new Ygsj();
/* 178 */     CopyIgnoreProperty.copy(dto, ygsj);
/* 179 */     ygsj.setYg001(yg001);
/* 180 */     ygsj.setFlag("0");
/* 181 */     ygsj.setTime(HBUtil.getSysdate());
/*     */     
/* 183 */     session.save(ygsj);
/*     */   }
/*     */   
/*     */   public void update(Long yg001, String lx, String ret) throws AppException {
/* 187 */     HBSession session = HBUtil.getHBSession();
/* 188 */     List<Ygsj> YgsjList = session.createQuery("from Ygsj where yg001='" + yg001 + "'").list();
/* 189 */     if (YgsjList.size() > 0) {
/* 190 */       Ygsj ygsj = YgsjList.get(0);
/* 191 */       ygsj.setPhasecode(lx);
/* 192 */       if (lx.equals("01")) {
/* 193 */         ygsj.setBlhj("鐢虫姤");
/* 194 */       } else if (lx.equals("02")) {
/* 195 */         ygsj.setBlhj("鍙楃悊");
/* 196 */       } else if (lx.equals("03")) {
/* 197 */         ygsj.setBlhj("鍔炵悊");
/* 198 */       } else if (lx.equals("04")) {
/* 199 */         ygsj.setBlhj("鍔炵粨");
/*     */       } else {
/* 201 */         ygsj.setBlhj("閫佽揪");
/*     */       } 
/* 203 */       String[] str = ret.split("\\|");
/* 204 */       String falg = str[0];
/* 205 */       String msg = "";
/* 206 */       if (str.length != 1) {
/* 207 */         msg = str[1];
/*     */       }
/* 209 */       Date now = new Date();
/* 210 */       ygsj.setFstime(now);
/* 211 */       ygsj.setFlag(falg);
/* 212 */       ygsj.setMsg(msg);
/* 213 */       session.update(ygsj);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ygzwutil\bs\YgNewBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
