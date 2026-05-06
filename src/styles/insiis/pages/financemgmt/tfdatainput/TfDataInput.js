function clear(){
	odin.reset();
}

function doSelect(record){
	document.all.aac001s.value =  record.aac001;
}

function doReset(){
	document.all.aac001s.value =  '';
}


function save(){
	odin.submit(document.all.tfdataInputForm, doSuccess, null);
}

function doSuccess(rm){
	alert("保存成功！");
	odin.reset();
}

function doSum(){
    var aae022 = document.all.aae022.value;	
    var aae020 = document.all.aae020.value;	
    var sum;
    sum = parseFloat(aae022)+parseFloat(aae020);
    document.all.aae058.value = sum;

}

	var canSave = true;
	var fileNameSim = "信息导出";
	var sheetNameSim ="信息导出";
    var querySQLSim = "";
    
    function query(){
	  var aae008s=document.all.aae008s.value;
	  var aae009s=document.all.aae009s.value;
	  var aae010s=document.all.aae010s.value;
	  var aae058s=document.all.aae058s.value;
	  var aab301s=document.all.aab301s.value;
	  var sql="";
	  sql="select a.aae008,a.aae009,a.aae010,a.aae022,a.aae020,a.aae058,b.aae011,b.aae036,b.ead185 from tf01 a,ad11 b where a.ead001=b.ead001 ";
	  if(aae008s==""){
	  	null;
	  }else{
	  	sql = sql +" and a.aae008='"+aae008s+"'";
	  }
	   if(aae009s==""){
	  	null;
	  }else{
	  	sql = sql +" and a.aae009 like '%"+aae009s+"%'";
	  }
	   if(aae010s==""){
	  	null;
	  }else{
	  	sql = sql +" and a.aae010='"+aae010s+"'";
	  }
	  if(aae058s==""){
	  	null;
	  }else{
	  	sql = sql +" and a.aae058='"+aae058s+"'";
	  }
	  if(aab301s==""){
	  	null;
	  }else{
	  	sql = sql +" and a.aab301='"+aab301s+"'";
	  }
	  querySQLSim="select sbp_public.f_Get_Codeview('AAE008',a.aae008) 开户行,a.aae009 开户名,a.aae010 银行账号 ,a.aae022 个人金额,a.aae020 单位金额,a.aae058 总金额,b.aae011 经办人,b.aae036 经办时间,b.ead185 支付时间 from tf01 a,ad11 b where a.ead001=b.ead001 ";
	  if(aae008s==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and a.aae008='"+aae008s+"'";
	  }
	   if(aae009s==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and a.aae009 like '%"+aae009s+"%'";
	  }
	   if(aae010s==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and a.aae010='"+aae010s+"'";
	  }
	  if(aae058s==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and a.aae058='"+aae058s+"'";
	  }
	  
	  if(aab301s==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and a.aab301='"+aab301s+"'";
	  }
	  var params = {};
	  params.querySQL = sql ;
	  params.sqlType = "SQL";
	  odin.loadPageGridWithQueryParams('gird2', params);
    }

function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
	}
	





