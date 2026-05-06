	var isAddOrEdit = 0; //0为新增，1为修改
	var fileNameSim = "药品信息";
	var sheetNameSim = "药品信息";
	var querySQLSim = "";

	function query(){
		var querySQL="select a.aaz231,a.aae030,a.aka044,a.aae031,a.ake001,a.gam001,a.aka042,a.aka041,a.ake002,a.eke039,a.eke040,a.aka063,a.aka070," +
				" sbp_public.f_Get_Codeview('AKA065',b.aka065) aka065,b.aka057," +
				" sbp_public.f_Get_Codeview('AKA065',c.aka065) aka0651,c.aka057 aka0571," +
				" sbp_public.f_Get_Codeview('AKA065',d.aka065) aka0652,d.aka057 aka0572," +
				" sbp_public.f_Get_Codeview('AKA065',e.aka065) aka0653,e.aka057 aka0573," +
				" sbp_public.f_Get_Codeview('AKA065',f.aka065) aka0654,f.aka057 aka0574," +
				" sbp_public.f_Get_Codeview('AKA065',g.aka065) aka0655,g.aka057 aka0575," +
				" DECODE(AKA022,'1','√') AKA022,DECODE(ALA011,'1','√') ALA011,DECODE(AMA011,'1','√') AMA011," +
				" DECODE(AKA033,'1','√') AKA033,DECODE(AKA035,'1','√') AKA035," +
				" sbp_public.f_Get_Codeview('AKA039',AKA039) AKA039," +
				" sbp_public.f_Get_Codeview('AKA038',AKA038) AKA038," +
				" sbp_public.f_Get_Codeview('AKA034',AKA034) AKA034," +
				" a.aka074 ,a.aka052,a.aka068,a.ake004,a.eke001,a.aae100," +
				" a.eke003,a.eke004,a.eke005,a.aae011,a.aae036,a.aae013,a.eke013,a.eke047,a.aka043,a.aka040,aka061,a.aka046,a.aka059 " +
				" from ka02 a,ka21 b,ka21 c,ka21 d,ka21 e,ka21 f,ka21 g " +
				" where a.aae016='1' " +
				" and b.ake001(+)=a.ake001 and b.eka018='10' " +
				" and c.ake001(+)=a.ake001 and c.eka018='30' " +
				" and d.ake001(+)=a.ake001 and d.eka018='40' " +
				" and e.ake001(+)=a.ake001 and e.eka018='60' " +
				" and f.ake001(+)=a.ake001 and f.eka018='70' " +
				" and g.ake001(+)=a.ake001 and g.eka018(+)='80' ";
		var q="";
		var aae036_bg=document.all.aae036_bg.value;
		aae036_bg = aae036_bg.replace(/\s|\-/g, "");//去掉所有空格及"-"
	   	if(aae036_bg.length>0){
			q += " and to_char(a.aae036,'yyyymmdd')>="+aae036_bg;
		}
		var aae036_ed=document.all.aae036_ed.value;
		aae036_ed = aae036_ed.replace(/\s|\-/g, "");//去掉所有空格及"-"
    	if(aae036_ed.length>0){
			q += " and to_char(a.aae036,'yyyymmdd')<="+aae036_ed;
		}
		var aae030_1=document.all.aae030_1.value;
		aae030_1 = aae030_1.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae030_1.length>0){
			q += " and a.aae030<="+aae030_1+" and nvl(a.aae031,99999999)>="+aae030_1+
				 " and b.aae030(+)<="+aae030_1+" and nvl(b.aae031(+),99999999)>="+aae030_1+
				 " and c.aae030(+)<="+aae030_1+" and nvl(c.aae031(+),99999999)>="+aae030_1+
				 " and d.aae030(+)<="+aae030_1+" and nvl(d.aae031(+),99999999)>="+aae030_1+
				 " and e.aae030(+)<="+aae030_1+" and nvl(e.aae031(+),99999999)>="+aae030_1+
				 " and f.aae030(+)<="+aae030_1+" and nvl(f.aae031(+),99999999)>="+aae030_1+
				 " and g.aae030(+)<="+aae030_1+" and nvl(g.aae031(+),99999999)>="+aae030_1;
		}
		var aae030_bg=document.all.aae030_bg.value;
		aae030_bg = aae030_bg.replace(/\s|\-/g, "");//去掉所有空格及"-"
	   	if(aae030_bg.length>0){
			q += " and a.aae030>="+aae030_bg;
		}
		var aae030_ed=document.all.aae030_ed.value;
		aae030_ed = aae030_ed.replace(/\s|\-/g, "");//去掉所有空格及"-"
    	if(aae030_ed.length>0){
			q += " and a.aae030<="+aae030_ed;
		}
		var sake001=document.all.sake001.value;
		if(sake001.length>0){
			q += " and a.ake001 like '%"+sake001+"%'";
		}
		var sake002=document.all.sake002.value;
		if(sake002.length>0){
			q += " and a.ake002 like '%"+sake002+"%'";
		}
		var saae100=document.all.saae100.value;
		if(saae100.length>0){
			q += " and a.aae100 = '"+saae100+"'";
		}
		var seke039=document.all.seke039.value;
		if(seke039.length>0){
			q += " and a.eke039 like '%"+seke039.toUpperCase()+"%'";
		}
		var seke040=document.all.seke040.value;
		if(seke040.length>0){
			q += " and a.eke040 like '%"+seke040.toUpperCase()+"%'";
		}
		var saka065=document.all.saka065.value;
		if(saka065.length>0){
			q += " and a.aka065='"+saka065+"'";
		}
		var saka063=document.all.saka063.value;
	  	if(saka063.length>0){
			q += " and a.aka063='"+saka063+"'";
		}
		var aka046=document.all.aka046.value;
		if(aka046.length>0){
			q += " and a.aka046='"+aka046+"'";
		}
		var sybz=document.all.sybz.value;
		if(sybz=='0'){
			q += " and a.aka022='1'";
		}
		if(sybz=='1'){
			q += " and a.aja006='1'";
		}
		if(sybz=='2'){
			q += " and a.ala011='1'";
		}
		if(sybz=='3'){
			q += " and a.aka033='1' order by ake001";
		}
		var aka038=document.all.aka038.value;
		if(aka038!=null&&aka038!=""){
			q += " and a.aka038='"+aka038+"'";
		}
		var eke007=document.all.eke007.value;
		if(eke007!=""&&eke007!=''){
			q += " and exists(select 1 from ka22 where ake001=a.ake001 and eke007='"+eke007+"' and aae100='1' " +
				 " and aae030<="+aae030_1+" and nvl(aae031,'99999999')>="+aae030_1+" )";
		}
		//20130312调整之后：以上条件和诊疗相同；以下条件为药品特有
		var aka047=document.all.aka047.value;
		if(aka047.length>0){
			q += " and a.aka047='"+aka047+"'";
		}
		var aka043=document.all.aka043.value;
		if(aka043.length>0){
			q += " and a.aka043 like '%"+aka043+"%'";
		}	  
		var aka061=document.all.aka061.value;
		if(aka061.length>0){
			q += " and a.aka061 like '%"+aka061+"%'";
		}	  
		var eke001=document.all.eke001.value;
		if(eke001.length>0){
			q += " and a.eke001 like '%"+eke001+"%'";
		}
		var aka039=document.all.aka039.value;
		if(aka039!=null&&aka039!=""){
			q += " and a.aka039='"+aka039+"'";
		}
		var aka034=document.all.aka034.value;
		if(aka034!=null&&aka034!=""){
			q += " and a.aka034='"+aka034+"'";
		}
		var seke013=document.all.seke013.value;
		if(seke013.length>0){
			q += " and a.eke013 like '%"+seke013+"%'";
		}
	 	querySQLSim = "select a.ake001 中心编码,ake002 中心名称,a.gam001 国家编码,aka070 中心剂型," +
				" sbp_public.f_Get_Codeview('AKA065',b.aka065) 职保分类,b.aka057 职保比例," +
				" sbp_public.f_Get_Codeview('AKA065',g.aka065) 合保分类,g.aka057 合保比例," +
				" sbp_public.f_Get_Codeview('AKA065',c.aka065) 离休分类,c.aka057 离休比例," +
				" sbp_public.f_Get_Codeview('AKA065',d.aka065) 老办法分类,d.aka057 老办法比例," +
				" sbp_public.f_Get_Codeview('AKA065',e.aka065) 工伤分类,e.aka057 工伤比例," +
				" sbp_public.f_Get_Codeview('AKA065',f.aka065) 生育分类,f.aka057 生育比例," +
	 			" DECODE(AKA022,'1','√') 职保使用标志,DECODE(ALA011,'1','√') 工伤使用标志," +
				" DECODE(AMA011,'1','√') 生育使用标志,DECODE(AKA033,'1','√') 合保使用标志,DECODE(AKA035,'1','√') 合保儿童使用标志," +
				" AKA043 招标通用名,AKA040 招标剂型,AKA074 招标规格,AKA061 招标商品名 ," +
	 			" eke001 生产厂家,aka042 包装材质,aka041 转换比,AKA068 参考价格,a.aae030 生效时间,a.aae031 失效时间 ,\n" +
				" sbp_public.f_Get_Codeview('AKA039',AKA039) 目录范围," +
				" sbp_public.f_Get_Codeview('AKA038',AKA038) 中心是否显示,sbp_public.f_Get_Codeview('AKA034',AKA034) 复方是否支付,"+
				" sbp_public.f_Get_Codeview('AKA046', AKA046) 监控标记,EKE047 限制标记,eke004 批次,eke039 拼音简码,a.aka059 业务操作备注," +
				" sbp_public.f_Get_Codeview('AAE100', a.aae100) 状态 " +
				" from ka02 a,ka21 b,ka21 c,ka21 d,ka21 e,ka21 f,ka21 g " +
				" where a.aae016='1' " +
				" and b.ake001(+)=a.ake001 and b.eka018='10' " +
				" and c.ake001(+)=a.ake001 and c.eka018='30' " +
				" and d.ake001(+)=a.ake001 and d.eka018='40' " +
				" and e.ake001(+)=a.ake001 and e.eka018='60' " +
				" and f.ake001(+)=a.ake001 and f.eka018='70' " +
				" and g.ake001(+)=a.ake001 and g.eka018='80' " +q;
		querySQL=querySQL+q;
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});		
	}
	
	function doRDbClick(grid,rowIndex,e){
		var ds=grid.store.data;    	
		ake001=ds.itemAt(rowIndex).get("ake001");
		var obj ={};
		if(MDParam.param1=='1'){
	 		obj.xianshi='1' ;
	 	}
		obj.biaoji="1";
		obj.ake001=ake001;
		obj.MDParam = MDParam;
 		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");
		if(rs){
//			query();
		}
	}
	
	function doAdd(cxobj){	
		if(MDParam.param1=='1'){
	 		cxobj.disable();
	 	 	return;
		}
		var obj ={};
		obj.biaoji="0";
		obj.MDParam = MDParam;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");	
	 	if(rs){
//	  		query();
	  	}
	}
	function openToStop(stop,params,record,rowIndex){
		var row= rowIndex;
		return	"<a href='javascript:showDetail("+row+")'>停用药品</a>";		
	}
	function showDetail(row){
    	var grid1Store=Ext.getCmp("queryList").store;
	    var ake001= grid1Store.data.itemAt(row).get("ake001");;
		
		var obj ={};	
		obj.biaoji="-1";//停止
		obj.MDParam = MDParam;
		obj.ake001=ake001;  
		
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");	
	  	if(rs){
	 // 	query();
	  	}
	}
	
	function expMyExcel(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
	}
	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

