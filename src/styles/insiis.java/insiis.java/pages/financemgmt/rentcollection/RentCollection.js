//查询
function get(){
	var eac064 = document.all.eac064.value;
	if(eac064==""){
		alert("请输入业务年月");
		return;
	}
//	var sql="";
//	sql="select a.aaz308,a.eac064,sum(a.ead214) ead214 ,sum(a.ead215) ead215 from ad42 a where a.eac064=''"+eac064+"' group by a.aaz308,a.eac064";
//	odin.loadPageGridWithQueryParams("Ad42",{querySQL:sql,sqlType:"SQL"});
	queryAd42(eac064,Ad42secc,Ad42fail);
}
function Ad42secc(response){
	
	var ad42ListStore=Ext.getCmp("ad42").store;
  	var ad42ListData=new Array(response.data.length);
  	for(var i=0;i<response.data.length;i++){
  		ad42ListData[i]=new Ext.data.Record({});
  		ad42ListData[i].data.aaz308=response.data[i].aaz308;
  	    ad42ListData[i].data.ead005=response.data[i].ead005;//账套编码
  	    ad42ListData[i].data.ead213=response.data[i].ead213;//项目名称
  		ad42ListData[i].data.eac064=response.data[i].eac064;//业务年月
  		ad42ListData[i].data.ead214=response.data[i].ead214;//本月收入
  		ad42ListData[i].data.ead215=response.data[i].ead215;//累计收入
  	}    
  	ad42ListStore.removeAll();   			
  	ad42ListStore.add(ad42ListData);  	
  	
}

function Ad42fail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
//增加
function add(){
	odin.setSelectValue('ead005',"");//账套编码
	odin.setSelectValue('ead014',"");//社保账套
	document.all.ead214.value="";//本月收入
	document.all.ead215.value="";//累计收入
	document.all.ead2142.value="";//
	document.all.ead2152.value="";//
	document.all.ead2143.value="";//
	document.all.ead2153.value="";//
	document.all.ead2144.value="";//
	document.all.ead2154.value="";//
	document.all.ead2145.value="";//
	document.all.ead2155.value="";//
	document.all.ead2146.value="";
	document.all.ead2156.value="";
	document.all.ead2147.value="";
	document.all.ead2157.value="";
	document.all.ead2148.value="";
	document.all.ead2158.value="";
	document.all.ead2149.value="";
	document.all.ead2159.value="";
		
}

//双击事件
function doubleclick(){
		var grid = Ext.getCmp('ad42');
 		var response = grid.getSelectionModel().getSelections()[0];
		selectAd42(response.data.aaz308,succ,null);
}

function succ(response){
	for(var i=0;i<response.data.length;i++){
		odin.setSelectValue('ead005',response.data[i].ead005);//账套编码
		document.all.ead212.value=response.data[i].ead212;//社会保险基金地税征收ID
		document.all.ead028.value=response.data[i].ead028;//财务实收实付ID
		document.all.aaz308.value=response.data[i].aaz308;//事件ID
		document.all.eac064.value=response.data[i].eac064;//业务年月
		document.all.eac121.value=response.data[i].eac121;//序号
		document.all.ead142.value=response.data[i].ead142;//摘要
		document.all.ead143.value=response.data[i].ead143;//借方金额
		document.all.ead144.value=response.data[i].ead144;//贷方金额
		document.all.ead145.value=response.data[i].ead145;//项目核算编码
		document.all.ead146.value=response.data[i].ead146;//部门核算编码
		document.all.ead147.value=response.data[i].ead147;//供应商编码
		document.all.ead148.value=response.data[i].ead148;//客户编码
		document.all.ead149.value=response.data[i].ead149;//导出汇总标记
		if(response.data[i].ead213=='10000101'){//财政到账基金款项代码
			document.all.ead214.value=response.data[i].ead214;
			document.all.ead215.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='10000201'){//财政到账基金款项代码
			document.all.ead2142.value=response.data[i].ead214;
			document.all.ead2152.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='10000106'){//财政到账基金款项代码
			document.all.ead2143.value=response.data[i].ead214;
			document.all.ead2153.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='10000206'){//财政到账基金款项代码
			document.all.ead2144.value=response.data[i].ead214;
			document.all.ead2154.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='100033'){//财政到账基金款项代码
			document.all.ead2145.value=response.data[i].ead214;
			document.all.ead2155.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='110001'){//财政到账基金款项代码
			document.all.ead2146.value=response.data[i].ead214;
			document.all.ead2156.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='110002'){//财政到账基金款项代码
			document.all.ead2147.value=response.data[i].ead214;
			document.all.ead2157.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='300001'){//财政到账基金款项代码
			document.all.ead2148.value=response.data[i].ead214;
			document.all.ead2158.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='400001'){//财政到账基金款项代码
			document.all.ead2149.value=response.data[i].ead214;
			document.all.ead2159.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='1000331'){//财政到账基金款项代码
			document.all.ead2145s.value=response.data[i].ead214;
			document.all.ead2155s.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='1000332'){//财政到账基金款项代码
			document.all.ead2145a.value=response.data[i].ead214;
			document.all.ead2155a.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='100001'){//财政到账基金款项代码
			document.all.ead2141.value=response.data[i].ead214;
			document.all.ead2151.value=response.data[i].ead215;
		}
		if(response.data[i].ead213=='100034'){//财政到账基金款项代码
			document.all.ead2141s.value=response.data[i].ead214;
			document.all.ead2151s.value=response.data[i].ead215;
		}
	}
}
//保存
function save(){
	odin.submit(RentCollectionFrom,doSuccess,dofail);
}
function doSuccess(){
	alert("保存成功");
	odin.reset();
}
function dofail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function sum(){
	var eac064 = document.all.eac064.value;
	if(eac064==""){
		alert("请输入业务年月");
		return;
	}
	doCount(eac064,succsum,failsum);
}
function succsum(response){
		
	//parseFloat
	
	//上解省级支出
	var ead2145s=document.all.ead2145s.value;
	var ead2145a=document.all.ead2145a.value;
	var ead2145=parseFloat(ead2145s)+parseFloat(ead2145a);
	document.all.ead2145.value=parseFloat(ead2145);
	var ead2146 = document.all.ead2146.value;
	var ead2147 = document.all.ead2147.value;
	var ead2141s = parseFloat(ead2146)+parseFloat(ead2147);
	document.all.ead2141s.value = parseFloat(ead2141s);
	if(response.data.length=='0'){
		document.all.ead215.value=parseFloat(document.all.ead214.value)+parseFloat("0");//企业单位
		document.all.ead2152.value=parseFloat(document.all.ead2142.value)+parseFloat("0");//企业个人
		document.all.ead2153.value=parseFloat(document.all.ead2143.value)+parseFloat("0");//统筹
		document.all.ead2154.value=parseFloat(document.all.ead2144.value)+parseFloat("0");//个人
		document.all.ead2155.value=parseFloat(document.all.ead2145.value)+parseFloat("0");//上解
		document.all.ead2156.value=parseFloat(document.all.ead2146.value)+parseFloat("0");//事业单位
		document.all.ead2157.value=parseFloat(document.all.ead2147.value)+parseFloat("0");//事业个人
		document.all.ead2158.value=parseFloat(document.all.ead2148.value)+parseFloat("0");//工伤
		document.all.ead2159.value=parseFloat(document.all.ead2149.value)+parseFloat("0");//生育
		document.all.ead2155s.value=parseFloat(document.all.ead2145s.value)+parseFloat("0");//上街企业
		document.all.ead2155a.value=parseFloat(document.all.ead2145a.value)+parseFloat("0");//上街自谋
		
	}else{
		for(var i=0;i<response.data.length;i++){
		if(response.data[i].ead213=='10000101'){
			document.all.ead215.value=parseFloat(document.all.ead214.value)+response.data[i].ead215;//
		}
		if(response.data[i].ead213=='10000201'){
			document.all.ead2152.value=parseFloat(document.all.ead2142.value)+response.data[i].ead215;//
		}
		if(response.data[i].ead213=='10000106'){
			document.all.ead2153.value=parseFloat(document.all.ead2143.value)+response.data[i].ead215;//
		}
		if(response.data[i].ead213=='10000206'){
			document.all.ead2154.value=parseFloat(document.all.ead2144.value)+response.data[i].ead215;//
		}
		if(response.data[i].ead213=='100033'){
			document.all.ead2155.value=parseFloat(document.all.ead2145.value)+response.data[i].ead215;//
		}
		
		if(response.data[i].ead213=='1000331'){
			document.all.ead2155s.value=parseFloat(document.all.ead2145s.value)+response.data[i].ead215;//
		}
		if(response.data[i].ead213=='1000332'){
			document.all.ead2155a.value=parseFloat(document.all.ead2145a.value)+response.data[i].ead215;//
		}
		
		if(response.data[i].ead213=='110001'){
			document.all.ead2156.value=parseFloat(document.all.ead2146.value)+response.data[i].ead215;//
		}
		if(response.data[i].ead213=='100034'){
			var ead2151s=parseFloat(document.all.ead2141s.value)+response.data[i].ead215;//
			document.all.ead2151s.value=ead2151s;
		}
		if(response.data[i].ead213=='110002'){
			document.all.ead2157.value=parseFloat(document.all.ead2147.value)+response.data[i].ead215;//
		}
		if(response.data[i].ead213=='300001'){
			document.all.ead2158.value=parseFloat(document.all.ead2148.value)+response.data[i].ead215;//
		}
		if(response.data[i].ead213=='400001'){
			document.all.ead2159.value=parseFloat(document.all.ead2149.value)+response.data[i].ead215;
		}
	}
	}
//事业
	var ead214 = document.all.ead214.value;
	var ead2142 = document.all.ead2142.value;
	var ead2143 = document.all.ead2143.value;
	var ead2144 = document.all.ead2144.value;
	var ead2141=parseFloat(ead214)+parseFloat(ead2142)+parseFloat(ead2143)+parseFloat(ead2144);
	document.all.ead2141.value=ead2141;
	var ead215 = document.all.ead215.value;
	var ead2152 = document.all.ead2152.value;
	var ead2153 = document.all.ead2153.value;
	var ead2154 = document.all.ead2154.value;
	var ead2151=parseFloat(ead215)+parseFloat(ead2152)+parseFloat(ead2153)+parseFloat(ead2154);
	
	
	
	document.all.ead2151.value=parseFloat(ead2151);
	//企业
	var ead2156 = document.all.ead2156.value;
	var ead2157 = document.all.ead2157.value;
	var ead2151s = parseFloat(ead2156)+parseFloat(ead2157);
	document.all.ead2151s.value = odin.round(ead2151s,2);
	//
	var ead2155s=document.all.ead2155s.value;
	var ead2155a=document.all.ead2155a.value;
	var ead2155=parseFloat(ead2155s)+parseFloat(ead2155a);
	document.all.ead2155.value=parseFloat(ead2155);
}
function failsum(){
	alert("fail");
}
function clear(){
//	document.all.ead214.value="";
//	document.all.ead215.value="";
//	document.all.ead2141.value="";
//	document.all.ead2151.value="";
//	document.all.ead2141s.value="";
//	document.all.ead2151s.value="";
//	document.all.ead2142.value="";
//	document.all.ead2152.value="";
//	document.all.ead2143.value="";
//	document.all.ead2153.value="";
//	document.all.ead2144.value="";
//	document.all.ead2154.value="";
//	document.all.ead2145.value="";
//	document.all.ead2155.value="";
//	document.all.ead2146.value="";
//	document.all.ead2156.value="";
//	document.all.ead2147.value="";
//	document.all.ead2157.value="";
//	document.all.ead2148.value="";
//	document.all.ead2158.value="";
//	document.all.ead2149.value="";
//	document.all.ead2159.value="";
odin.reset();
	
}



