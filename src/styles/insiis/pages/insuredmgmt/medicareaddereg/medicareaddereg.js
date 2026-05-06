    function compute(){}
    function query(){}
    
    //////////////////桌面清屏/////////////////
	 function clear()
	 {
       	odin.reset();	
	 } 
	 
	  //////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null && rs.data.aaz001!=null && rs.data.aaz001!=""){
    	   getUnitsInsureInfo(rs);
    
        }
    }

var aaz001_find;
 /////////////////////////通过组织ID检索单位险种信息///////////////
     function getUnitsInsureInfo(response){

    	  var addStore2 = Ext.getCmp('ab02').store;
    	 addStore2.removeAll();
     	
     	aaz001_find=response.data.aaz001;
        document.all.aab001.value=response.data.aab001;
                document.all.aab001_.value=response.data.aab001;
                document.all.aab004_.value=response.data.aab004;
        document.all.aaz001.value=response.data.aaz001;
            if(aaz001_find=='' || aaz001_find==null){
        	alert("请先填写单位！");
        	return;
        }
        checkaaz001(aaz001_find,checkSuccess,null);
     }
     
      function checkSuccess(response){
   		var eab026=response.data.eab026;
   		if(eab026=="1"){
   			alert("输入的单位已经注销！");
   			return;
   		}
   		var aab019=response.data.aab019;
   		if(aab019=="10" || aab019=="40" ||aab019=="50"){
   			odin.setSelectValue('aac012','21');
   			//document.all.aac012.value="21";
   		}else if(aab019=="20" || aab019=="21" ||aab019=="22"||aab019=="23"||aab019=="24"){
   			odin.setSelectValue('aac012','13');
   		}else if(aab019=="30" ){
   			odin.setSelectValue('aac012','11');
   		}else if(aab019=="31" ){
   			odin.setSelectValue('aac012','12');
   		}else if(aab019=="60" ){
   			odin.setSelectValue('aac012','28');
   		}else if(aab019=="00"){
   			odin.setSelectValue('aac012','51');
   		}else if(aab019=="70"){
   			odin.setSelectValue('aac012','22');
   		}
   		
   		
   		document.all.eab014.value=response.data.eab014;
   		
   		eac151check();
   }
   
   
   
   
///////////得到参保身份///////////
function eac151check(){
	if(aaz001_find=='' || aaz001_find==null){
		alert("请先选择单位！");
		return ;
	}
	var aac012=document.all.aac012.value;	

	findEac066(aac012,getEac066Success,null);

}

function getEac066Success(response){
	odin.reSetSelectData('eac066',response.data);
	odin.setSelectValue('eac066',response.data[0].key);
	geteac151()
}
function geteac151(){
	var eac066_units=document.all.eac066.value;
  	if(aaz001_find!=""){
		getUnitsInfo(aaz001_find,eac066_units,getOrgInsureInfoSuccess,getOrgInsureInfoFail);
  	}	
}


////////////////////////检索单位险种信息回调成功//////////////////////////
   	 function getOrgInsureInfoSuccess(response){
  		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  		    ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=response.data[i].aae140;	
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aab033=response.data[i].aab033;
  			ab02Data[i].data.aaa027=response.data[i].aaa027;
  			ab02Data[i].data.ezd001=response.data[i].ezd001;
  			ab02Data[i].data.eac086=response.data[i].eac086;
				ab02Data[i].data.aae180_upper=response.data[i].aae180_upper;
				ab02Data[i].data.aae180_lower=response.data[i].aae180_lower;
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 
     } 
     
     
       function getOrgInsureInfoFail(response){
		odin.showErrorMessage(response);
		clear();
	}
     
     ////////////控制日期格式////////////
 	function time(){
	var data=SysParam.opym;
	document.all.aae030_str.value=data;
}
    
    
     ////////////////////修改本次参保时间//////////////////////////
     function changeTime(obj){
     	var time = document.all.aae030_str.value;
		document.all.aae030.value =time;		
     	var data=SysParam.opym;
     	if(time>data){
     		alert("参保时间大于经办时间");
     		document.all.aae030_str.value=SysParam.opym;
				return;
     	}
     } 
       
       
       //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  	var aac050=document.all.aac050.value;
	   var aae160="";
	   switch (aac050){
        case "01" : aae160="12";
        break;
        case "02" : aae160="21";
        break; 
        case "03" : aae160="30";
        break;
        case "04" : aae160="40";
        break;
        case "20" : aae160="G2";
        break;
        default :   aae160="G3";
        } 
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
	   odin.setSelectValue("aae160",aae160);

    }
    
    
     ///////////////////////过滤征缴费率////////////////////////
     function filterAaz289(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aae140 = rowData.get('aae140');
        //alert(field);
        //var filter = "aaa105="+aae140+"";
	    if(field == 'aaz289'){
           odin.loadDataForSelectStore('aaz289_filter','AAZ289',aae140,null);
        }    
     }	
    
    
    function getEac066(){
	    var aac012=document.all.aac012.value;
		if(aac012==''|| aac012==null){
			alert("请先填写人员身份！");
		}else{
			findEac066(aac012,findEac066Success,null);
		}
    }
    ///////////得到参保身份///////////
function findEac066Success(response){
	odin.reSetSelectData('eac066',response.data);
	odin.setSelectValue('eac066',response.data[0].key);
	findUnitsInfureInfo();
}
    
         //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
     	var aac012 = document.all.aac012.value;	
     	     	if(aac012=='' || aac012==null ){
     			alert("请先填写单位！");
     			odin.reset();
     	}
     	
     		var aa=false;
     		var ab02Store=Ext.getCmp("ab02").store;
		for(i=0;i<ab02Store.data.length; i++){
			if(ab02Store.data.itemAt(i).get("check")!=null && ab02Store.data.itemAt(i).get("check")!=false && ab02Store.data.itemAt(i).get("check")!="0"){
				aa=true;
				break;
			}
		}
		if(aa==false){
			alert("没有增加的险种，请先勾选");
  			return false;
		}
     	
     	
		var gridData=readExcel("7");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];//序号
	           	ac01Data[i].data.aae135=gridData[i][1].replace(/\s|\-/g, "");//身份证
                ac01Data[i].data.aac003=gridData[i][2].replace(/\s|\-/g, "");//姓名
	  	    	ac01Data[i].data.aac009=gridData[i][3];//户籍
	  			ac01Data[i].data.alerttime=gridData[i][4];//参保年月
	  			ac01Data[i].data.aic020=gridData[i][5];//缴费基数
	  			ac01Data[i].data.aac013=gridData[i][6];//用工性质		
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
             var ab02Json = odin.getGridJsonData("ab02");
        checkPersonBatchInsureInfo(ac01Json,aac012,aaz001_find,ab02Json,checkPersonBatchInsureSuccess,null);  
	 }
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i] = new Ext.data.Record(response.data[i]);
 			ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
  			if(response.data[i].aic020=='' || response.data[i].aic020==null){
  				ac01Data[i].data.aic020="0";
  			}else{
  				ac01Data[i].data.aic020=response.data[i].aic020;//缴费基数
  			}

  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	 
	 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
	 	//odin.reset();
	 }
	 
	   function save(){
     	
     	document.all.aae030.value =document.all.aae030_str.value;	
     	
     	var aa=false
     	var ab02Store=Ext.getCmp("ab02").store;
  		if(ab02Store.data.length==0){
  			alert("没有增加的险种，请不要点击保存");
  			return false;
  		}
     	for(i=0;i<ab02Store.data.length; i++){
			if(ab02Store.data.itemAt(i).get("check")!=null && ab02Store.data.itemAt(i).get("check")!=false && ab02Store.data.itemAt(i).get("check")!="0"){
				aa=true;
				break;
			}
		}
		if(aa==false){
			alert("没有增加的险种，请不要点击保存");
  			return false;
		}else{
			var h=0;
			for(var k=0;k<ab02Store.data.length; k++){
				var aae140=ab02Store.data.itemAt(k).get("aae140");
				var check=ab02Store.data.itemAt(k).get("check");
				if(aae140=="20"&&check==true){
					h=h+1;
				}
			}
			if(h>1){
				alert("批量增加时不能同时增加多个基本医疗险种");
				return false;
			}
			
			
			var hh=0;
			for(var k=0;k<ab02Store.data.length; k++){
				var aae140=ab02Store.data.itemAt(k).get("aae140");
				var check=ab02Store.data.itemAt(k).get("check");
				if(aae140=="30"&&check==true){
					hh=hh+1;
				}
			}
			if(hh>1){
				alert("批量增加时不能同时增加多个工伤险种");
				return false;
			}
			
		}
     	
     	
     	var ac01Store=Ext.getCmp("ac01").store;
     	if(ac01Store.data.length==0){
  			alert("没有增加的人，请不要点击保存");
  			return false;
  		}
  		var ss=1;
  		for(i=0;i<ac01Store.data.length; i++){
			if(ac01Store.data.itemAt(i).get("check")!=null && ac01Store.data.itemAt(i).get("check")!=false && ac01Store.data.itemAt(i).get("check")!=""){
				ss=2;
				break;
			}
		}
		if(ss==1){
			alert("没有勾选人，请不要点击保存");
			return false;
		}
     	
     	

     	
     	
     	odin.getGridJsonData("ac01");
     	odin.getGridJsonData("ab02");
     	odin.submit(document.medicareaddForm,saveSuccess,failfun);
     }
     
     ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');
		sele(response.data,seleSucc,null); 
		var addStore = Ext.getCmp('ac01').store;	
		var listData = new Array();  
		var j=0; 
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == false){
				listData[j]={};		
				listData[j].num=addStore.data.itemAt(i).get('num');	
					listData[j].eac001=addStore.data.itemAt(i).get('eac001');	
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].alerttime=addStore.data.itemAt(i).get('alerttime');
				listData[j].aac009=addStore.data.itemAt(i).get('aac009');
				listData[j].aic020=addStore.data.itemAt(i).get('aic020');
				listData[j].aac013=addStore.data.itemAt(i).get('aac013');
				listData[j].error=addStore.data.itemAt(i).get('error');
								
				j++;
			   }	
		}
     	var addData = Array(j);
		for (var i = 0; i < j; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		}	
    	addStore.removeAll();
  		addStore.add(addData);
  		
  		var ac01Store = Ext.getCmp('ac01').store;	
  		if(ac01Store.data.length==0){
  			odin.reset();	
  		}
		
	}
	function seleSucc(response){
		if(response.data!=null&&response.data!='')
		var tip=new Array();
		var msg=response.data
		tip=msg.split(",");
		for(i=0;i<tip.length;i++){
			if(tip[i]!='交易成功'&&!tip[i].match('全民参保【交易成功】持卡库*')&&tip[i]!=''&&tip!='此字段变更不发起交易')
			alert(tip[i]);
	}
	}	
	//退休失败导出
     function expExcelData2(){
		expExcel("ac01");	
     }

