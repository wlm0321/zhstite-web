	var canSave = true;
	var fileNameSim = "规定病对应目录库导出";
	var sheetNameSim ="规定病对应目录库导出";
    var querySQLSim = "";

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
function expPersonInfo(){
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}	
 
function tt(record,index){
 		document.all.ake003_11.value=record.get('key') 	;
}

	function getInfo1(){
	 	var s1='';
	 	var aka035=document.all.aka035.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka035.length>0) {
			s1+=" and c.aka035='" + aka035+"'" ;
		}
	 	var ake003=document.all.ake0031.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake003.length>0) {
			s1+=" and b.ake003='" + ake003+"'" ;
		}
	 	var ake001=document.all.ake001_1.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake001.length>0) {
			s1+=" and b.ake001='" + ake001+"'" ;
		}		
	 	var ake002=document.all.ake002_1.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake002.length>0) {
		    s1+=" and b.ake002 like '%" + ake002+"%'" ;
		}
	 	var aka020=document.all.aka020_1.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka020.length>0) {
		    s1+=" and b.eke039 like '%" +aka020.toUpperCase()+"%'" ;
		}
	 	var aka021=document.all.aka021_1.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka021.length>0) {
			s1+=" and b.eke040 like '%" + aka021.toUpperCase()+"%'" ;
		} 
	 	var aae030_1=document.all.aae030_1.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae030_1.length>0){
			s1+=" and a.aae030<="+aae030_1+" and nvl(a.aae031,99999999)>="+aae030_1;
		}
	 	var aae030_bg=document.all.aae030_bg.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
	    if(aae030_bg.length>0){
			s1+=" and a.aae030>="+aae030_bg;
		}
	 	var aae030_ed=document.all.aae030_ed.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
    	if(aae030_ed>0){
			s1+=" and a.aae030<="+aae030_ed;
		}
		
		var s2='';
	 	var aka035=document.all.aka035.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka035.length>0) {
			s2+=" and c.aka035='" + aka035+"'" ;
		}
	 	var ake003=document.all.ake0031.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake003.length>0) {
			s2+=" and b.ake003='" + ake003+"'" ;
		}
	 	var ake001=document.all.ake001_1.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake001.length>0) {
			s2+=" and b.eka007='" + ake001+"'" ;
		}		
	 	var ake002=document.all.ake002_1.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake002.length>0) {
		    s2+=" and b.aka110 like '%" + ake002+"%'" ;
		}
	 	var aka020=document.all.aka020_1.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka020.length>0) {
		    s2+=" and b.aka066 like '%" +aka020.toUpperCase()+"%'" ;
		}
	 	var aka021=document.all.aka021_1.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka021.length>0) {
			s2+=" and b.eka006 like '%" + aka021.toUpperCase()+"%'" ;
		} 
	 	var aae030_1=document.all.aae030_1.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae030_1.length>0){
			s2+=" and a.aae030<="+aae030_1+" and nvl(a.aae031,99999999)>="+aae030_1;
		}
	 	var aae030_bg=document.all.aae030_bg.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
	    if(aae030_bg.length>0){
			s2+=" and a.aae030>="+aae030_bg;
		}
	 	var aae030_ed=document.all.aae030_ed.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
    	if(aae030_ed>0){
			s2+=" and a.aae030<="+aae030_ed;
		}
		
		var sql=" select ake002,eke070,aae030,aae031, aka057 ,aae100,aaz254,ake001,aae036,eke013,aka070,eke047,eke004,aae013," +
				" aka043,aka061,aka074,aka041,eke001,aka042,aka044 " +
				" from( " +
				" select b.ake002,c.eke070,a.aae030, a.aae031,a.aka057,a.aae100,a.aaz254,b.ake001,to_char(a.aae036,'YYYY-mm-dd hh24:mm:ss') aae036," +
				" b.eke013,b.aka070,b.eke047,b.eke004,b.aae013,b.aka043,b.aka061,b.aka074,b.aka041,b.eke001,b.aka042,b.aka044 " +
				" from Ka17 a ,Ka02 b,Ka08 c where a.ake001=b.ake001 and a.aka120=c.aka035 and a.aae100='1' " + s1+
				" union all " + 
				" select b.ake002,c.eke070,a.aae030, a.aae031,a.aka057,a.aae100,a.aaz254,b.ake001,to_char(a.aae036,'YYYY-mm-dd hh24:mm:ss') aae036 ," +
				" b.eke013,null aka070,null eke047,null eke004,null aae013,null aka043,b.aka061,null aka074,null aka041,null eke001,null aka042,null aka044 " +
				" from Ka17 a,Ka03 b,Ka08 c where a.ake001=b.ake001 and a.aka120=c.aka035 and a.aae100='1'  " +s1+
				" union all "+
				" select b.aka110 ake002,c.eke070,a.aae030,a.aae031,a.aka057,a.aae100,a.aaz254,b.eka007 ake001,to_char(a.aae036,'YYYY-mm-dd hh24:mm:ss') aae036 ,"+
				" null eke013,null aka070,null eke047,null eke004,null aae013,null aka043,b.aka110 aka061,null aka074,null aka041,null eke001,null aka042,null aka044 "+
				" from ka17 a,ka05 b,ka08 c where a.ake001=b.eka007 and a.aka120=c.aka035 and a.aae100='1' "+s2+
				") order by aae036 desc ";
				
		odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
		
		querySQLSim=" select ake001 省统一编码,eke013 "+'"'+"13位编码"+'"'+" ,ake002 中心名称 ,aka070 中心剂型 , aae030 生效日期 ,aae031 失效日期 ," +
				" eke070 病种名称, aka057 自负比例,aae036 变更日期 , sbp_public.f_Get_Codeview('AAE100', aae100) 状态,aae013 限制内容," +
				" aka043 招标通用名,aka061 招标商品名,aka074 规格,aka041 转换比,eke001 生产产家,aka042 包装材质,aka044 招标编码 from ( " +
					" select b.ake002,eke013,c.eke070,a.aae030,a.aae031,a.aka057,a.aae100,a.aaz254,b.ake001," +
					" to_char(a.aae036,'YYYY-mm-dd hh24:mm:ss') aae036,b.aka070,b.aae013,b.aka043,b.aka061," +
					" b.aka074,b.aka041,b.eke001,b.aka042,b.aka044  " +
					" from Ka17 a,Ka02 b,Ka08 c " +
					" where a.ake001=b.ake001 and a.aka120=c.aka035 and a.aae100='1' " + s1+
					" union all " + 
					" select b.ake002,b.eke013,c.eke070,a.aae030, a.aae031,a.aka057,a.aae100,a.aaz254,b.ake001," +
					" to_char(a.aae036,'YYYY-mm-dd hh24:mm:ss') aae036,null aka070,null aae013,null aka043,b.aka061," +
					" null aka074,null aka041,null eke001,null aka042,null aka044 " +
					" from Ka17 a,Ka03 b,Ka08 c " +
					" where a.ake001=b.ake001 and a.aka120=c.aka035 and a.aae100='1' "+s1+
					" union all "+
					" select b.aka110 ake002,null eke013,c.eke070,a.aae030,a.aae031,a.aka057,a.aae100,a.aaz254,b.eka007 ake001,"+
					" to_char(a.aae036,'YYYY-mm-dd hh24:mm:ss') aae036 ,"+
					" null aka070,null aae013,null aka043,b.aka110 aka061,null aka074,null aka041,null eke001,null aka042,null aka044 "+
					" from ka17 a,ka05 b,ka08 c where a.ake001=b.eka007 and a.aka120=c.aka035 and a.aae100='1' "+s2+
					") order by aae036 desc";
  	}
	function query1(){
		var aka035 = document.all.aka035.value;
 		if(document.all.aka035.value==""){
	  		alert("请先选择特殊病种再进行维护");
	  		return false;   
	  	}
 		if(document.all.ake003.value==""){
	  		alert("目录类别不能为空");
	  		return false;   
	  	}
	  	var aka035=document.all.aka035.value.replace(/(^\s*)|(\s*$)/g, "");
	  	var s1='';
	 	var ake003=document.all.ake003.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake003.length>0) {
			s1+=" and a.ake003='" + ake003+"'" ;
		}
	 	var ake001=document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake001.length>0) {
			s1+=" and a.ake001='" + ake001+"'" ;
		}		
	 	var ake002=document.all.ake002.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake002.length>0) {
		    s1+=" and a.ake002 like '%" + ake002+"%'" ;
		}
	 	var aka020=document.all.aka020.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka020.length>0) {
		    s1+=" and a.eke039 like '%" +aka020.toUpperCase()+"%'" ;
		}
	 	var aka021=document.all.aka021.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka021.length>0) {
			s1+=" and a.eke040 like '%" + aka021.toUpperCase()+"%'" ;
		} 
	 	var aae030=document.all.aae030.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae030.length>0){
			s1+=" and a.aae030<="+aae030+" and nvl(a.aae031,99999999)>="+aae030;
		}
		
		var date=SysParam.sysdate;
		var yyyy=date.getFullYear();
		var s2='';
	 	var ake003=document.all.ake003.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake003.length>0) {
			s2+=" and a.ake003='" + ake003+"'" ;
		}
	 	var ake001=document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake001.length>0) {
			s2+=" and a.eka007='" + ake001+"'" ;
		}		
	 	var ake002=document.all.ake002.value.replace(/(^\s*)|(\s*$)/g, "");
		if (ake002.length>0) {
		    s2+=" and a.aka110 like '%" + ake002+"%'" ;
		}
	 	var aka020=document.all.aka020.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka020.length>0) {
		    s2+=" and a.aka066 like '%" +aka020.toUpperCase()+"%'" ;
		}
	 	var aka021=document.all.aka021.value.replace(/(^\s*)|(\s*$)/g, "");
		if (aka021.length>0) {
			s2+=" and a.eka006 like '%" + aka021.toUpperCase()+"%'" ;
		} 
//	 	var aae030=document.all.aae030.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
//		if(aae030.length>0){
//			s2+=" and a.aae030<="+aae030+" and nvl(a.aae031,99999999)>="+aae030;
//		}
		
		var sql=" select a.ake003,a.ake001,a.ake002,a.aka052,b.aka065,a.aae100,b.aka057,a.aae030,a.aae031,a.eke013,a.aka070," +
				" a.eke047,a.eke004,a.aka043,a.aka061,a.aka074,a.aka041,a.eke001,a.aka042 ,'" +aka035+"' aka035 "+
				" from Ka02 a,Ka21 b " +
				" where not exists(select 1 from Ka17 c where a.ake001=c.ake001 and c.aae100='1' and c.aka120='" + aka035+"') " +
					" and a.ake001=b.ake001 and b.eka018='10' "+s1+
				" union all "+
				" select a.ake003,a.ake001,a.ake002,a.aka052,a.aka065,a.aae100,b.aka057,a.aae030,a.aae031,a.eke013,null aka070," +
				" a.eke047,null eke004,null aka043,a.aka061,null aka074,null aka041,null eke001,null aka042, '" +aka035+"' aka035 "+
				" from Ka03 a ,Ka21 b " +
				" where not exists(select 1 from Ka17 c where a.ake001=c.ake001 and c.aae100='1' and c.aka120='" + aka035+"') " +
					"and a.ake001=b.ake001 and b.eka018='10' "+s1 +
				" union all "+
				" select a.ake003,a.Eka007 ake001,a.Aka110 ake002,null aka052,a.aka065,a.aae100, " +
				" a.aka069 aka057,to_number('"+yyyy+"0101') aae030,null aae031,null eke013,null aka070, " +
				" null eke047,null eke004,null aka043,null aka061,null aka074,null aka041,null eke001,null aka042, '"+aka035+"' aka035 " +
				" from Ka05 a " +
				" where not exists(select 1 from Ka17 c where a.eka007=c.ake001 and c.aae100='1' and c.aka120='" + aka035+"')" +s2;
		//odin.alert(sql);
		odin.loadPageGridWithQueryParams("grid2",{querySQL:sql,sqlType:"SQL"});
  	}
  	 
  	 function save(cxobj){
  	 	if(MDParam.param1=='1'){
	 		cxobj.disable();
	 	 	return;
	 	}
  	 	if(document.all.aka035.value==""){
  	      alert("请选择要添加项目的特殊病种");
  	      return false;   
  	    }
		document.all.biaoji.value="1";
		var store = odin.ext.getCmp('grid2').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
			odin.getCheckGridToJsonData("grid1");
			odin.getCheckGridToJsonData("grid2");	
            odin.submit(document.EspecialDiseaseMgmtForm,doSuccess,null);  
		   } 
	}
	function doSuccess(){
  		alert("增加成功");
  		getInfo1();
  		query1();
  	}
  	
  	function update(cxobj){
  		if(MDParam.param1=='1'){
	 		cxobj.disable();
	 	 	return;
	 	}
  		document.all.biaoji.value="2";
	  	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{  	  	     		
			odin.getCheckGridToJsonData("grid1");	
			odin.getCheckGridToJsonData("grid2");	
            odin.submit(document.EspecialDiseaseMgmtForm,doSuccess1,null);  
		}    
	}
	function doSuccess1(){
  		alert("删除成功");
  		getInfo1();
  	}

