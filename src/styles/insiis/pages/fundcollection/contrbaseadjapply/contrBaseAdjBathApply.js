var aaz001;

   
        	////////////控制日期格式////////////
 	function time(){
	var data=SysParam.opym;
	document.all.end.value=data;
			document.all.eac156.value="1";
		document.all.checkednew.checked=true;
	
}

function getUnitsInsureInfo(response){
	 aaz001=response.data.aaz001;
	if(aaz001!=null){
		checkUnitsInsureState(aaz001,UnitsInsureSuccfun,null);
	}
	document.all.aaz001.value=aaz001;
	document.all.aaz001_.value=aaz001;
	document.all.aab001_.value=response.data.aab001;
	document.all.aab004_.value=response.data.aab004;
}

////单位参加的险种
function UnitsInsureSuccfun(response){
	var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aab033=response.data[i].aab033;	
  			ab02Data[i].data.ezd001=response.data[i].ezd001;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}
/////单位下正常参加险种的人员 
function PersonInfoSuccfun(response){
	var eac084=document.all.eac084.value;
	var ab02Store=Ext.getCmp("ac01").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aac003=response.data[i].aac003;	
  			ab02Data[i].data.aae135=response.data[i].aae135;	
  			ab02Data[i].data.eac066=response.data[i].eac066;	
  			ab02Data[i].data.aic020=eac084;	
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}

function setEac084(){
	var eac084=document.all.eac084.value;
	var i;
		var addDate=Ext.getCmp('ac01').store;
		for(i=0;i<addDate.data.length; i++){
			addDate.data.itemAt(i).set("aic020",eac084);
		}
}


//function setAae003(){
//	var begin=document.all.begin.value;
//	var end=document.all.end.value;
//	if(begin!='' && end==''){
//		return false;
//	}else if(begin=='' && end!=''){
//		return false;
//	}else if(begin!='' && end!=''){
//		if(begin>end){
//			alert("起始时间大于结束时间");
//			document.all.begin.value="";
//			return false;
//		}else{
//			document.all.checked.checked=true;
//			document.all.eae013.value="1";
//			var ab02Store=Ext.getCmp("time").store;
//  			ab02Store.removeAll();
//			var j=0;
//			while(begin<=end){
//				odin.addGridRowData('time',{check:true,aae003:begin});
//				begin=Date.addMonthYM(begin,1);
//				begin=""+begin;
//				if(begin.length==4){
//					begin='19'+begin;
//				}
//				j++;
//			}
//		}
//	} 
//}	



function setAae003(){
	var begin=document.all.begin.value;
	var end=document.all.end.value;
	var data=SysParam.opym;
	var date=data;
	if(begin!='' && end==''){
		return false;
	}else if(begin=='' && end!=''){
		return false;
	}else if(begin!='' && end!=''){
		if(parseFloat(begin)>parseFloat(end)){
			alert("起始时间大于结束时间");
			document.all.begin.value="";
			return false;
		}else if(parseFloat(begin)<parseFloat(end)){//改历史缴费基数
			document.all.checked.checked=true;
			document.all.eae013.value="1";
			if(parseFloat(end)==parseFloat(date)){
				document.all.eac156.value="1";
				document.all.checkednew.checked=true;
			}
			var ab02Store=Ext.getCmp("time").store;
  			ab02Store.removeAll();
			var j=0;
			while(begin<=end){
				odin.addGridRowData('time',{check:true,aae003:begin});
				begin=Date.addMonthYM(begin,1);
				begin=""+begin;
				if(begin.length==4){
					begin='19'+begin;
				}
				j++;
			}
		}else if(parseFloat(begin)==parseFloat(date)&&parseFloat(end)==parseFloat(date)){//只改当前缴费基数
			document.all.eac156.value="1";
			document.all.checkednew.checked=true;
			document.all.checked.checked=false;
			document.all.eae013.value="0";
		}
	} 
	
}



function setEnd(){
	var end=document.all.end.value;
	var begin=document.all.begin.value;
	if(begin!=null&&begin!=""){
		if(begin>end){
			alert("起始时间大于结束时间");
			document.all.end.value="";
			return false;
		}
	}
	var data=SysParam.opym;
	var date=data;
	if(end>date){
		alert("结束时间不能大于当前时间");
		document.all.end.value=date;
			document.all.eac156.value="1";
		document.all.checkednew.checked=true;
		return false;
	}else if(end==date){
		document.all.eac156.value="1";
		document.all.checkednew.checked=true;
	}else if(end!=date){
		document.all.checkednew.checked=false;
		document.all.eac156.value="0";
	}
	
		var ab02Store=Ext.getCmp("time").store;
  			ab02Store.removeAll();
			var j=0;
			while(begin<=end){
				odin.addGridRowData('time',{check:true,aae003:begin});
				begin=Date.addMonthYM(begin,1);
				begin=""+begin;
				if(begin.length==4){
					begin='19'+begin;
				}
				j++;
			}
}




///根据征收方式获取缴费方式
	function getEaa035()
	{
		var aab033 = document.all.aab033.value;
		if(aab033 == null){
			aab033 = "";
		}
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
		}else{
			odin.setSelectValue('eaa035','2');
		}
	}


  var num=1;
    function changeFlag(){
       num++;
	   if(num%2==0){
	      document.all.checked.value="1";
	   }else{
	   	  document.all.checked.value="0";
	   }
    } 

 var sum=1;
    function changeFlag1(){
    	sum++;
    	if(sum%2==0){
    		document.all.eac156.value="1";
    	}else{
    		document.all.eac156.value="0";
    	}
    }


  /////////////////////选中标记///////////////////////////	
    var num=1;
    function changeFlag2(){
       num++;
	   if(num%2==0){
	      document.all.checkFlag.checked=true;
	      if(aaz001!=""){
	         getPersonInfoByAaz001(aaz001,PersonInfoSuccfun,null);
	      }
	      return;
	   }else{
	   	  document.all.checkFlag.checked=false;
	   	  var ac01Store=Ext.getCmp("ac01").store;
	   	  ac01Store.removeAll();
	   }
    } 



function save(){
	var checked1=document.all.checked.value;
	if(checked1!="1"){
		document.all.checked.value="0";
	}
	
	var aab033 = document.all.aab033.value;
		if(aab033 == null){
			aab033 = "";
		}
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
		}else{
			odin.setSelectValue('eaa035','2');
		}
	
		odin.getGridJsonData("ab02");
     	odin.getGridJsonData("ac01");
     	odin.getGridJsonData("time");
     	odin.submit(document.baseAdjBathAppl_wanghForm,saveSuccess,failfun);
}
function saveSuccess(){
	alert("保存成功！");
	odin.reset();
}

	 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
	 	//odin.reset();
	 }
function clear(){
	odin.reset();
}
function query(){}
function compute(){}


  //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
     	if(aaz001==null){
     		alert("请先查询单位！");
     		odin.reset();
     		return;
     	}
     	
		var gridData=readExcel("3");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];//序号
	  			ac01Data[i].data.aac003=gridData[i][1];//姓名
	  			ac01Data[i].data.aae135=gridData[i][2];//身份证
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
        checkPersonBatchInsure(ac01Json,aaz001,checkPersonBatchInsureSuccess,checkfail);  
	 }
	 
	 function checkfail(response){
	 	odin.showErrorMessage(response);
		odin.reset();
	 }
	 
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var eac084=document.all.eac084.value;
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=Ext.getCmp("ac01").store.data.itemAt(i).get('num');//序号
     		ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
	  		ac01Data[i].data.aac003=response.data[i].aac003;//姓名
	  		ac01Data[i].data.aae135=response.data[i].aae135;//身份证
	  		ac01Data[i].data.eac066=response.data[i].eac066;;
	  		ac01Data[i].data.aic020=eac084;
  			ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }

