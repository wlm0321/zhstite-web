
function clear(){
	odin.reset();
}
function compute(){
}
function query(){
}

var aac001;
function checkPersonInfo(record){
	var addStore = Ext.getCmp('list').store;
    addStore.removeAll();
    var addStore2 = Ext.getCmp('list2').store;
    addStore2.removeAll();
    
    aac001=record.aac001;
	document.all.aac001.value=aac001;
	document.all.eac001.value=record.eac001;
	document.all.aac003.value=record.aac003;
	document.all.aac007.value=record.aac007;
	document.all.aae135.value=record.aae135;
	if(aac001!=""){     
			 getPersonnelShuXingtwo(aac001,checkPersonInfoSuccess,checkPersonInsuStateFail);
			 getPersonRegtwo(aac001,getPersonRegSuccess,null);
			 getInjury(aac001,getInjurySucc,null);			 
	}  
}

function getInjurySucc(response){
	if(response.data==true)
		alert("请先减少单独工伤险种，在做增加!");
}

function getUnitsInsureInfo(){
		var addStore = Ext.getCmp('list').store;
    addStore.removeAll();
    
    odin.setSelectValue("aac012",'');
    odin.setSelectValue("eac066",'');
}

	function checkPersonInsuStateFail(response){
  	      odin.showErrorMessage(response);
  	     //odin.reset();
  	}

//得到人员的特殊属性
function checkPersonInfoSuccess(response){ 			
	if(response.data.eac077==''){
		var a="0";
		odin.setSelectValue('eac077',a);
	}else{
		odin.setSelectValue('eac077',response.data.eac077) ;
	}
	if(response.data.eac125==''){
		var a="0";
		odin.setSelectValue('eac125',a);
	}else{
		odin.setSelectValue('eac125',response.data.eac125) ;
	}
	 if(response.data.eac147==''){
		var a="0";
		odin.setSelectValue('eac147',a);
	}else{
		odin.setSelectValue('eac147',response.data.eac147) ;
	}
	if(response.data.eac148==''){
		var a="0";
		odin.setSelectValue('eac148',a);
	}else{
		odin.setSelectValue('eac148',response.data.eac148) ;
	}
	if(response.data.eac122==''){
		var a="0";
		odin.setSelectValue('eac122',a);
	}else{
		odin.setSelectValue('eac122',response.data.eac122) ;
	}
	if(response.data.eac122!=''){
		odin.setSelectValue('aac012',response.data.aac012);
	}
	if(document.all.eac122.value=="0"){
		var aac004=response.data.aac004;
  		var aac006=response.data.aac006;
  		var data=SysParam.sysdate.format('Ymd');
  		var birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
  		var today=parseFloat(data.toString().substring(0,4))*12*30+parseFloat(data.toString().substring(4,6))*30+parseFloat(data.toString().substring(6,8));
  		var nl=parseInt(parseInt(today)-parseInt(birth));
  		if(aac004=="1"){
  			if(parseInt(nl)>21600){
  				odin.confirm("该人员到了退休年龄，是否还继续做参保?",check10);
  			}
  		}else if(aac004=="2"){
  			if(parseInt(nl)>18000){
  				odin.confirm("该人员到了退休年龄，是否还继续做参保?",check10);
  			}
  		}
	}
	
	if(response.data.eac075==''){
		var a="0";
		odin.setSelectValue('eac075',a);
	}else{
		odin.setSelectValue('eac075',response.data.eac075) ;
	}
		
}


function check10(btn){
		if(btn!="ok"){
			odin.reset();
		}else{
			odin.setSelectValue('eac122',"1");
		}
}	

//////////////得到人员正在参保的险种//////////////
  	function getPersonRegSuccess(response){
  		var addStore = Ext.getCmp('list2').store;
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aaz159 = response.data[i].aaz159;
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.lasttime = response.data[i].lasttime;
				addData[i].data.aae030_str=response.data[i].aae030;
				addData[i].data.aic001=response.data[i].aic001;
				addData[i].data.aac033_str=response.data[i].aac033;
				addData[i].data.eac070=response.data[i].eac070;
				addData[i].data.aac008=response.data[i].aac008;
				addData[i].data.aab050_str=response.data[i].aab050.toString();
				addData[i].data.aac001=response.data[i].aac001;
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz001 = response.data[i].aaz001;
				addData[i].data.aac013 = response.data[i].aac013;
				addData[i].data.aab004 = response.data[i].aab004;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;	
				var ezd0011=response.data[i].ezd001;	
				if(ezd0011==''){
					addData[i].data.ezd001="00";
				}else{
					addData[i].data.ezd001 = ezd0011;
				}
				addData[i].data.aic020=response.data[i].aic020;
				addData[i].data.aac031=response.data[i].aac031;
			}
			addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
		}
  	}


///////////得到参保身份///////////
function eac151check(){
	var eac147=document.all.eac147.value;
	var aac012=document.all.aac012.value;	
	if(aac012=='91'){
		odin.setSelectValue('eac148','1');
	}else{
		odin.setSelectValue('eac148','0');
	}
	if(aac012=='90'){
		odin.setSelectValue('eac147','1');
	}else{
		if(eac147=='1'){
			odin.setSelectValue('eac147','1');
		}else{
			odin.setSelectValue('eac147','0');
		}
	}
	
	findEac066two(aac012,findEac066Success,null);
}

function findEac066Success(response){
	odin.reSetSelectData('eac066',response.data);
	odin.setSelectValue('eac066',response.data[0].key);
	geteac151();
}

function geteac151(){
	var eac066_units=document.all.eac066.value;
	if(eac066_units==null || eac066_units==''){
		alert("请填写个人身份！");
	}else{
	 if(eac066_units=="50" ){
	  	odin.ext.getCmp('eac151').enable();
	  }else{
	  	odin.ext.getCmp('eac151').disable();
	  }	 
	}
  	change();	
}

function change(){
	var aaz001 = document.all.aaz001.value;
	var eac066 = document.all.eac066.value;
	var aac001 = document.all.aac001.value
	if(aaz001==null||aaz001==0){
		alert('请选择单位!');
		return false;
	}
	if(aac001==null||aac001==0){
		alert('请选择人员!');
		return false;
	}
	if(eac066==null||eac066==''){
		alert('请选择参保身份!');
		return false;
	}
	checkaaz001two(aaz001,checkSuccess,null);
}

function checkSuccess(response){
		var aaz001 = document.all.aaz001.value;
   		var eab026=response.data.eab026;
   		var eac066 = document.all.eac066.value;
   		if(eab026=="1"){
   			alert("输入的单位已经注销！");
   			return false;
   		}else{
   			getPersonInsurance(aaz001,eac066,personInsuranceSuccess,null);
   		}
 	}

 




function personInsuranceSuccess(response){
	var aic020=document.all.aic020.value;
	var aae030=document.all.aae035_str.value;
	var addStore = Ext.getCmp('list').store;
	var addData = null;
	if (response.data != null && response.data !=''&&response.data.length>0){
		addData = Array(response.data.length);
	    for (var i = 0; i < response.data.length; i++) {
	    	addData[i] = new Ext.data.Record({});
	    	addData[i].data.aae140 = response.data[i].aae140;
	    	addData[i].data.aaz289 = response.data[i].aaz289;
	    	addData[i].data.ezd001 = response.data[i].ezd001;
	    	addData[i].data.aab033 = response.data[i].aab033;
	    	addData[i].data.eac086 = response.data[i].eac086;
	    	addData[i].data.eaa018 = response.data[i].eaa018;
	    	addData[i].data.aae030=aae030;
			addData[i].data.aae180_upper=response.data[i].aae180_upper;
			var aae180_upper=response.data[i].aae180_upper;
			addData[i].data.aae180_lower=response.data[i].aae180_lower;
			var aae180_lower=response.data[i].aae180_lower;
					if(aae180_upper > aic020 && aic020 > aae180_lower){
						addData[i].data.aic020=aic020;
					}else if(aic020 < aae180_lower||aic020 == aae180_lower){
						addData[i].data.aic020=aae180_lower;
					}else if(aae180_upper < aic020||aae180_upper == aic020){
						addData[i].data.aic020=aae180_upper;
					}
	    	if(response.data[i].eaa018=='1')
	    		addData[i].data.check=true;
	    	else
	    		addData[i].data.check=false;
	    	}  
	}
	addStore.removeAll();
	addStore.add(addData);
}

	////////////控制日期格式////////////
function time(){
	var data=SysParam.opym;
	document.all.aae035_str.value=data;
	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
}


  function setAic020two(){
  	 setAic020Valuetwo(setAic020ValueSuccess,null);
  }
  
  function setAic020ValueSuccess(response){
  	var aic020=response.data;
  	document.all.aic020.value=Math.round(aic020);
  }

  //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  var aac050=document.all.aac050.value;
	   var aae160="";
	   switch (aac050){
        case "01" : aae160="10";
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

function changes(e){
 	var grid = e.grid;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var columnData = grid.store.getAt(column);
    var rowData=grid.store.getAt(row);
	if(rowData.get("aae140")=='20'||rowData.get("aae140")=='21'||rowData.get("aae140")=='22'||rowData.get("aae140")=='23'){
    	if(column==15){
    		var aic020=document.all.aic020.value;
	   		if(rowData.get("aic020")==aic020){
	   			 e.cancel = false;
	   		}else{
	   			e.cancel=true;
	   		}	
	   }
    }
 }
 
 function aic020changes(e){
	var grid = e.grid;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var columnData = grid.store.getAt(column);
    var rowData=grid.store.getAt(row);
    var aic020=rowData.get("aic020");
    var aae180_lower=rowData.get("aae180_lower");
    var aae180_upper=rowData.get("aae180_upper");
    if(aae180_upper>aic020 && aic020>aae180_lower){
		rowData.set("aic020",aic020);
	}else if(aic020<aae180_lower||aic020==aae180_lower){
		rowData.set("aic020",aae180_lower);
	}else if(aae180_upper<aic020||aae180_upper==aic020){
		rowData.set("aic020",aae180_upper);
	}
	
	var time_new=rowData.get("alerttime");
	var data=SysParam.opym;
	var systime=data;
	if(time_new>systime){
		alert("险种的变更时间大于当前业务时间");
		rowData.set("alerttime",systime);
		return ;
	}
	var aac007=document.all.aac007.value;
	aac007=aac007.replace(/\s|\-/g, "");
	aac007=(aac007.toString()).substring(0,6);
	if(time_new<aac007){
		alert("险种的变更时间不能小于参加工作时间");
		rowData.set("alerttime",systime);
		return ;
	}
	var aac001_time=document.all.aac001.value;
	var aae140_time=rowData.get("aae140");
	findlasttime(aac001_time,aae140_time,findlasttimeSuccfun,null);
	findcuttime(aac001_time,aae140_time,findcuttimeSuccfun,null);
	function findcuttimeSuccfun(response){
		var cuttime=response.data;
		if(cuttime!=null||cuttime!=0){
			if(time_new<cuttime){
				alert("参保时间必须大于等于最后一次减少时间"+cuttime);
		rowData.set("alerttime",systime);
			return;
			}
		}
	}
	function findlasttimeSuccfun(response){
		var lasttime=response.data;
		if(time_new<lasttime||time_new==lasttime){
			alert("参保时间必须大于最后一次缴费时间"+lasttime);
		rowData.set("alerttime",systime);
			return;
		}
	}
}
 
 	function aic020check(response){
		var i;
		var aic020=document.all.aic020.value;
		var addDate=Ext.getCmp('list').store;
		for(i=0;i<addDate.data.length; i++){
				var aae180_upper=addDate.data.itemAt(i).get("aae180_upper");
				var aae180_lower=addDate.data.itemAt(i).get("aae180_lower");
				if(aae180_upper>aic020 && aic020>aae180_lower){
					addDate.data.itemAt(i).set("aic020",aic020);
				}else if(aic020<aae180_lower||aic020==aae180_lower){
					addDate.data.itemAt(i).set("aic020",aae180_lower);
				}else if(aae180_upper<aic020||aic020==aae180_upper){
					addDate.data.itemAt(i).set("aic020",aae180_upper);
				}
		}
     }
     
     	////////////////////修改本次参保时间//////////////////////////
     function changeTime(obj){
     	var aaz001=document.all.aaz001.value;
     	if(aaz001=='' || aaz001==null){
			alert("请先选择单位，再修改时间！");
			document.all.aae035_str.value=SysParam.opym;
			return ;
		}
     	
     	var time = document.all.aae035_str.value;
     		document.all.aae035.value=time;
     	var data=SysParam.opym;
     	if(time>data){
     		alert("参保时间大于经办时间");
     		document.all.aae035_str.value=SysParam.opym;
				return;
     	}else{
     		var i;
			var addDate=Ext.getCmp('list').store;
			for(i=0;i<addDate.data.length; i++){
				var aae140=addDate.data.itemAt(i).get("aae140");
				if(aae140=="10"||aae140=="11"){
					addDate.data.itemAt(i).set("aae030",time);
					findlasttime(aac001,aae140,checklasttimeSuccfun,null);
					 
					 function checklasttimeSuccfun(response){
						var lasttime=response.data.key;
						var cuttime=response.data.value;
						var time_new=document.all.aae035_str. value;
						if(time_new<lasttime||time_new==lasttime){
							alert("参保时间必须大于最后一次缴费时间"+lasttime);
							rowData.set("aae030",SysParam.opym);
							return;
						}
						if(time_new<cuttime){
							alert("参保时间必须大于等于最后一次减少时间"+cuttime);
							rowData.set("aae030",SysParam.opym);
							return;
						}
					} 
					
				}
			}
     	}
     }
     
    
   //////////检查该险种人员在保状态///////////	
    function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
    	var aaz001 = document.all.aaz001.value;
    	var aac001 = document.all.aac001.value;
    	var eac066 = document.all.eac066.value;
    	var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
    	if(check==true){
    		var listStore=Ext.getCmp("list").store;
	    	var saveData = new Array(); 
	    	var j=0;   
	 		for(var i=0;i<listStore.data.length;i++){  
	 			var check = listStore.data.itemAt(i).get('check');
	    		if(check==true){
		    		saveData[j]={};
		    		saveData[j].check=listStore.data.itemAt(i).get("check");
		    		saveData[j].aae140=listStore.data.itemAt(i).get("aae140");
		    		saveData[j].ezd001=listStore.data.itemAt(i).get("ezd001");
		    		saveData[j].aaz289=listStore.data.itemAt(i).get("aaz289");
		    		saveData[j].aab033=listStore.data.itemAt(i).get("aab033");
		    		saveData[j].eac086=listStore.data.itemAt(i).get("eac086");
		    		j++;	
		  		}
	 		}			
	    	var ac01Data = Ext.util.JSON.encode(saveData);
			checkInsurance(aaz001,aac001,ac01Data,eac066,checkInsuranceSuess,checkPersonInsuStateFail);  
    	}
    	
    }

function checkInsuranceSuess(){
}

function save(){
	odin.submit(document.InsureReg_wanghForm,saveSuccess,checkPersonInsuStateFail);
}

function saveSuccess(){
	alert("保存成功");
}

