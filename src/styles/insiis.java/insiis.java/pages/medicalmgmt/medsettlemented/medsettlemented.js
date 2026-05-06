
var  clflag="0";//处理标志
function onSave(){
	document.all.cflag.value=   "生成本地月结算数据";
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('afc001')=="0" )){
  	       isCheck = true;
  	    }
  	}
  	if(clflag=='1'){
  		alert("正在处理中请不要重复操作！");
  	}
  	if(isCheck==false){
  	   alert("请选择可月结算数据");
  	}else{  	
	  	odin.getGridJsonData("grid1");
	  	clflag='1';
	  	document.all.flag.value='0'; 
	 	odin.submit(document.all.thisForm,saveSuccess,null);
  	}
}

function saveSuccess(){
	alert("计算成功");
	clflag='0';
 
	onQuery();
}

 function    doChange(){
 	
 	document.all.cflag.value=  "应付保存";
 	
 	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('afc001')=="0" )){
  	       isCheck = true;
  	    }
  	}
  	if(clflag=='1'){
  		alert("正在处理中请不要重复操作！");
  		return;
  	}
  	if(isCheck==false){
  	   alert("请选择可月结算数据");
  	}else{  	
	  	odin.getGridJsonData("grid1");
	  	clflag='1';
	  	document.all.flag.value='1'; 
	 	odin.submit(document.all.thisForm,saveSuccess,null);
 }}
  function    doChange1(){
  		document.all.cflag.value=  "应收保存";
  		
 	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('afc002')=="0" )){
  	       isCheck = true;
  	    }
  	}
  	if(clflag=='1'){
  		alert("正在处理中请不要重复操作！");
  		return;
  	}
  	if(isCheck==false){
  	   alert("请选择可月结算数据");
  	}else{  	
	  	odin.getGridJsonData("grid1");
	  	clflag='1';
	  	document.all.flag.value='2'; 
	 	odin.submit(document.all.thisForm,saveSuccess,null);
 }}
 
 
 function onQuery( ){
 	var zt  ='KF30';
 	if (document.all.afc001.value=='0'){
 		zt='KF20';
 	}
 	var querySQL="select b.aaz107,A.akb101,b.aaz272,a.afc002,a.afc001,a.aae030,a.aae031,a.akb100,a.afc004," +
 			" b.ake056,b.akb065,b.ekb009,b.akb079,b.ekb022,b.ekb021,b.ekb014,b.ekb015,b.akb068,b.ekb002,b.ekb005," +
 			" b.ekb017,b.ekb004,b.ekb003,b.akb094,b.ekb001,b.akb069,b.akc264,b.aae013" +
		" from (select min(afc001) afc001, min(afc002) afc002,min( aae030) aae030,min(aae031) aae031,sum(akb100) akb100," +
			" afc004,min(EAD028) ead028,sum(AKB101) akb101 from kf29 a where  1=1 " ;
	 if(document.all.afc001.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.afc001="+document.all.afc001.value;
	 }
	if(document.all.afc002.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.afc002="+document.all.afc002.value;
	 }
	 
	  	 if(document.all.ake010_bg.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.aae030<="+document.all.ake010_bg.value.toString().replace(/(-)/g,"");
	 }
	 	  	 if(document.all.ake010_ed.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.aae031>="+document.all.ake010_ed.value.toString().replace(/(-)/g,"");
	 }
	 	 	  	 if(document.all.afc004.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.afc004="+document.all.afc004.value;
	 }
	 

querySQL=querySQL+"  group by afc004  ) a,\n" + 
zt +
" b " +
"where a.ead028=b.aaz272(+)";
 	
	var params = {};
		params.querySQL =querySQL ;
		params.sqlType = "SQL";
	odin.loadPageGridWithQueryParams('grid1', params);
 }
 
 
 
 
 function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
 
}
 



function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

