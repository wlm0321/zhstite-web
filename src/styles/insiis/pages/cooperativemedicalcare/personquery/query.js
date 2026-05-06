function query(){
	
}
function clear(){
	odon.reset();
}
function compute(){
	
}
function save(){
	
}
function expExcelData(){
		expExcel("grid3");
	 }
function changeToUrl3(value, params, record,rowIndex,colIndex,ds){
		var aab001 = value;
		return "<a href=javascript:loadOrgPage('"+aab001+"')>"+aab001+"</a>";
}
function checkPersonInfo(record){
	//alert(record.aac001);
	var aac001 = record.aac001;
	getBasicInformation(aac001,getBasicInformationSuccess,getBasicInformationFail);
	getInsureCollectInfo(aac001,"25","","","",null,"0",getInsureCollectInfoSuccess,getInsureCollectInfoFail);
}

function getBasicInformationSuccess(response){;
	
	document.all.eaz088.value = response.data.eaz088;
	document.all.aae005.value = response.data.aae005;
	document.all.aae006.value = response.data.aae006;
	document.all.aae013.value = response.data.aae013;
	document.all.eac132.value = response.data.eac132;
	document.all.eac137.value = response.data.eac137;
	document.all.eac138.value = response.data.eac138;
	document.all.aac003.value = response.data.aac003;
	document.all.aae135.value = response.data.aae135;
	document.all.eac149.value = response.data.eac149;
	
	var aaa156=response.data.aaa156;
	var eac133=response.data.eac133;
	var eac134=response.data.eac134;
	var eac135=response.data.eac135;
	var eac130=response.data.eac130;
	var eac131=response.data.eac131;
	var eaz079=response.data.eaz079;
	
	var eac166=response.data.eac166;
	
	odin.setSelectValue("aaa156",aaa156);
	odin.setSelectValue("eac133",eac133);
	odin.setSelectValue("eac134",eac134);
	odin.setSelectValue("eac135",eac135);
	odin.setSelectValue("eac130",eac130);
	odin.setSelectValue("eac131",eac131);
	odin.setSelectValue("eaz079",eaz079);
	odin.setSelectValue("hkc326",response.data.hkc326);
	odin.setSelectValue("hkc327",response.data.hkc327);
	odin.setSelectValue("eac166",eac166);
}
 function getHkc327(){
 
 }
function getBasicInformationFail(response){
	odin.showErrorMessage(response);
}

function getInsureCollectInfoSuccess(response){
	//alert("aaaaaaaaaa");
  		//alert(response.data.ac43Lst.length)
		var gryjje = 0;
		var grhzje = 0;
		var dwyjje = 0;
		var dwhzje = 0;
  		var collectStore=Ext.getCmp("list").store;
  		var collectData=new Array(response.data.ac43Lst.length);
  		//var bzdzh = document.all.bzdzh.value;
  		var bzdzh = 0;
  		for(var i=0;i<response.data.ac43Lst.length;i++){
  			collectData[i]=new Ext.data.Record({});
            collectData[i].data.year=response.data.ac43Lst[i].year;           
            collectData[i].data.aae140=response.data.ac43Lst[i].aae140;
            collectData[i].data.aaz223=response.data.ac43Lst[i].aaz223;	
            collectData[i].data.ezd001=response.data.ac43Lst[i].ezd001;
            collectData[i].data.aae002=response.data.ac43Lst[i].aae002;
            collectData[i].data.aae003=response.data.ac43Lst[i].aae003;
            collectData[i].data.aic020=response.data.ac43Lst[i].aic020;
            collectData[i].data.eac003=response.data.ac43Lst[i].eac003;	
            collectData[i].data.aae058=response.data.ac43Lst[i].aae058;	  
            collectData[i].data.aae020=response.data.ac43Lst[i].aae020;	
            collectData[i].data.aae022=response.data.ac43Lst[i].aae022;
            collectData[i].data.aae021=response.data.ac43Lst[i].aae021;	 	
            collectData[i].data.aae023=response.data.ac43Lst[i].aae023;	
            collectData[i].data.aae024=response.data.ac43Lst[i].aae024;	
            collectData[i].data.aae025=response.data.ac43Lst[i].aae025;	
            collectData[i].data.aae026=response.data.ac43Lst[i].aae026;	
            collectData[i].data.aae027=response.data.ac43Lst[i].aae027;
            collectData[i].data.aab001=response.data.ac43Lst[i].aab001;
            collectData[i].data.aab004=response.data.ac43Lst[i].aab004;
            collectData[i].data.aae017=response.data.ac43Lst[i].aae017;
            collectData[i].data.aae078=response.data.ac43Lst[i].aae078;
            collectData[i].data.eac002=response.data.ac43Lst[i].eac002;	
            collectData[i].data.aaa121=response.data.ac43Lst[i].aaa121;	
            collectData[i].data.aaa115=response.data.ac43Lst[i].aaa115;
            collectData[i].data.aaz289=response.data.ac43Lst[i].aaz289;
            collectData[i].data.aae079=response.data.ac43Lst[i].aae079;
            var dss=parseFloat(response.data.ac43Lst[i].aae021)+parseFloat(response.data.ac43Lst[i].aae023)+parseFloat(response.data.ac43Lst[i].aae025)+parseFloat(response.data.ac43Lst[i].aae027)+parseFloat(response.data.ac43Lst[i].aae029);
       		collectData[i].data.grje=(Math.round(dss*100))/100;
       		if(response.data.ac43Lst[i].aae140=="13"){
       			 var bzdzhje= parseFloat(response.data.ac43Lst[i].aae058)*parseFloat(bzdzh);
       			 collectData[i].data.bzdje=(Math.round(bzdzhje*100))/100;
       		}else{
       			collectData[i].data.bzdje =0;
       		}
       		gryjje = gryjje + response.data.ac43Lst[i].aae022;
		  	grhzje = grhzje + response.data.ac43Lst[i].aae023;
		  	dwyjje = dwyjje + response.data.ac43Lst[i].aae020;
		  	dwhzje = dwhzje + response.data.ac43Lst[i].aae021;
  		} 
//  		document.all.gryjje.value = gryjje.toFixed(2);
//  		document.all.grhzje.value = grhzje.toFixed(2);
//  		document.all.dwyjje.value = dwyjje.toFixed(2);
//  		document.all.dwhzje.value = dwhzje.toFixed(2);
  		collectStore.removeAll();
  		collectStore.add(collectData);  	
	
}

function getInsureCollectInfoFail(response){
	odin.showErrorMessage(response);
}


