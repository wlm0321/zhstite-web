  //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  var aac050=document.all.aac050.value;
	   var aae160="";
	   switch (aac050){
        case "01" : aae160="16";
        break;
        case "02" : aae160="21";
        break; 
        case "03" : aae160="30";
        break;
        case "04" : aae160="40";
        break;
        case "20" : aae160="G2";
        break;
        case "21" : aae160="G3"
        break;
        default :   aae160="12";
        } 
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
	   odin.setSelectValue("aae160",aae160);

    }
	
	
	  	
  	////////////控制日期格式////////////
function time(){
	document.all.aac007.value=SysParam.sysdate.format('Ymd');
	document.all.aac033.value=SysParam.sysdate.format('Ymd');
	document.all.aab050.value=SysParam.sysdate.format('Ymd');
	document.all.aae030.value=SysParam.sysdate.format('Ymd');
}


 	
 	   /////////////////////回调失败//////////////////////////////
	function failfun(response){
		odin.showErrorMessage(response);
		//odin.reset();
	}
 	
 	 function clear(){
     	odin.reset();
     }
     
     function query(){}
     
     function compute(){}
     
      var aac001,aac006;
    function checkPersonInfo(record){
    	document.all.aaz001.value='';
    	document.all.aab004.value='';
    	document.all.aab001.value='';
       	var addStore1 = Ext.getCmp('list2').store;
    	 addStore1.removeAll();
    	 
  	    aac001=record.aac001;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=record.eac001;
  		document.all.aac003.value=record.aac003;
  		aac006=record.aac006;
  		if(record.aac007!=''||record.aac007!=null){
  			document.all.aac007.value=record.aac007;
  		}
  		
  		if(aac001!=""){     
			 getPersonReg(aac001,getPersonRegSuccess,null);			 
		}  	
  		
    }
  	
  	function getPersonRegSuccess(response){
  		if(response.data!=null&&response.data!=''){
  			alert("该人员在系统中有在保险种，不符合重新认定人员规则，请仔细检查！");
  			odin.reset();
  		}
  	}
  	
  	
  	
var aaz001_units;
function getUnitsInsureInfo(){
  	    var aac001=document.all.aac001.value;
  	    if(aac001==null||aac001==""){
  		   alert("请先做人员信息的检索,再检索单位信息");
  		   odin.reset();
  		   return ;
  		}
  		aaz001_units=document.all.aaz001.value;
  		checkaaz001(aaz001_units,checkSuccess,null);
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
   		}
   		document.all.eab014.value=response.data.eab014;
   		
   		eac151check();
   }
   
   

   
///////////得到参保身份///////////
function eac151check(){
	if(aaz001_units=='' || aaz001_units==null){
		alert("请先选择单位！");
		return ;
	}
	var aac012=document.all.aac012.value;	
	findEac066(aac012,findEac066Success,null);
}

function findEac066Success(response){
	odin.reSetSelectData('eac066',response.data);
	odin.setSelectValue('eac066',response.data[0].key);
	geteac151();
}

function geteac151(){
	var eac066_units=document.all.eac066.value;
  	if(aaz001_units!=""){
		 getUnits(aaz001_units,eac066_units,0,getOrgInsureInfoSuccess,getUnitsInsureInfoFailfun);
  	}	
}

   function getUnitsInsureInfoFailfun(response){
		odin.showErrorMessage(response);
		clear();
	}
	
	
	//////返回单位查询险种信息//////////////////////
    function getOrgInsureInfoSuccess(response){
     	var addStore = Ext.getCmp('list2').store;
     	var aac013=document.all.aac013.value;
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			var i;
			for (i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.check =true; 
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz001 = response.data[i].aaz001;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;	
				addData[i].data.ezd001 = response.data[i].ezd001;
				addData[i].data.aac013 = aac013;
				addData[i].data.aae180_upper=response.data[i].aae180_upper;
				addData[i].data.aae180_lower=response.data[i].aae180_lower;
				if(response.data[i].aae140=="50"){
					if(aac013=="2"){
							if(response.data[i].aaz289=="5002"){
								addData[i].data.check =false; 
							}else if(response.data[i].aaz289=="5001"){
								addData[i].data.check =true; 
							}
					}else if(aac013=="3"){
						if(response.data[i].aaz289=="5002"){
								addData[i].data.check =true; 
						}else if(response.data[i].aaz289=="5001"){
								addData[i].data.check =false; 
						}
					}
				}
			}
			addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
		}
     }
     
  	function addaac013(response){
		var aac013=document.all.aac013.value;
		var i;
		var addDate=Ext.getCmp('list2').store;
		for(i=0;i<addDate.data.length; i++){
			addDate.data.itemAt(i).set("aac013",aac013);
			if(aac013=="2"){
				if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==true){
					if(addDate.data.itemAt(i).get("aaz289")=="5002"){
						addDate.data.itemAt(i).set("check",false);
					}
				}else if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==false){
					if(addDate.data.itemAt(i).get("aaz289")=="5001"){
						addDate.data.itemAt(i).set("check",true);
					}
				}
			}else if(aac013=="3"){
				if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==true){
					if(addDate.data.itemAt(i).get("aaz289")=="5001"){
						addDate.data.itemAt(i).set("check",false);
					}
				}else if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==false){
					if(addDate.data.itemAt(i).get("aaz289")=="5002"){
						addDate.data.itemAt(i).set("check",true);
					}
				}
			}
		}
	}
     
   

function changeTime(){
	var aac007=document.all.aac007.value;
	var aac033=document.all.aac033.value;
	var aab050=document.all.aab050.value;
	var aae030=document.all.aae030.value;
	var sysdate=SysParam.sysdate.format('Ymd');
	if(aac007!=''||aac007!=null){
		if(aac007>sysdate){
			alert("参加工作时间不能大于当前日期");
			document.all.aac007.value=sysdate;
			return false;
		}
	}
	if(aac033!=''||aac033!=null){
		if(aac033>sysdate){
			alert("首次参保日期不能大于当前日期");
			document.all.aac033.value=sysdate;
			return false;
		}
	}
	if((aac007!=''||aac007!=null)&&(aac033!=''||aac033!=null)){
		if(aac007>aac033){
			alert("参加工作时间不能大于首次参保时间");
			document.all.aac033.value=aac007;
			return false;
		}
		if(aac007<aac006||aac007==aac006){
			alert("参加工作时间不能小于等于出生时间");
			document.all.aac033.value=sysdate;
			return false;
		}
	}
	if(aab050!=''||aab050!=null){
		if(aab050>sysdate){
			alert("进单位参保日期不能大于当前日期");
			document.all.aab050.value=sysdate;
			return false;
		}
	}
	if(aae030!=''||aae030!=null){
		if(aae030>sysdate){
			alert("离开单位参保日期不能大于当前日期");
			document.all.aae030.value=sysdate;
			return false;
		}
	}
	if((aab050!=''||aab050!=null)&&(aae030!=''||aae030!=null)){
		if(aab050>aae030){
			alert("进单位时间不能大于离开单位时间");
			document.all.aae030.value=sysdate;
			return false;
		}
	}
	if((aab050!=''||aab050!=null)&&(aae030!=''||aae030!=null)&&(aac033!=''||aac033!=null)){
		if(aab050<aac033){
			alert("进单位时间不能小于首次参保时间");
			document.all.aae030.value=aac033;
			return false;
		}
		if(aae030<aac033){
			alert("离开单位时间不能小于首次参保时间");
			document.all.aae030.value=sysdate;
			return false;
		}
	}
}

  function save(){
  		var aa=false
     	odin.ext.getCmp('list2').stopEditing(); 
      	odin.getGridJsonData("list2"); 
     	var ab02Store=Ext.getCmp("list2").store;
  		var ab02Data=new Array(ab02Store.data.length);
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
		}
		
		odin.submit(document.personread_wanghForm,saveSuccess,failfun);
  }

  
  function saveSuccess(){
  	alert("保存成功");
    		odin.reset();
  }

