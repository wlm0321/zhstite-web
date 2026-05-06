    var canSave = false;  
    function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	canSave = false;
    }
    function checkpeoplesuc(response){
      	if(response.data==0){
      		alert("该人员没有参加职保或没有做职保终止");
      		odin.reset();
      	}
    }
      	function findpeoplesuc(response){
      		if(response.data==0){
      	alert("不符合办理按月领取养老金手续");
      	odin.reset();
      	}
      }
     function doSelect(record){
     	var eac061 = 1;
    //人员ID
	document.all.aac001.value = record.aac001;
	var aac001 = document.all.aac001.value;
	//人员证件编码 
	document.all.aae135.value = record.aae135;
	//人员姓名
	document.all.aac003.value = record.aac003;
	document.all.aac004.value = record.aac004;
	var aac004 = record.aac004;
   findpeople(aac001,findpeoplesuc,null);
     	if(aac004=="1")
		document.all.aac006.value=(parseFloat(record.aac006.toString().substring(0,4))+parseFloat(60)).toString()+""+record.aac006.toString().substring(4,6);
	else if(aac004=="2")
		document.all.aac006.value=(parseFloat(record.aac006.toString().substring(0,4))+parseFloat(50)).toString()+""+record.aac006.toString().substring(4,6);
	else
		document.all.aac006.value=(parseFloat(record.aac006.toString().substring(0,4))+parseFloat(60)).toString()+""+record.aac006.toString().substring(4,6);
     	checkpeople(aac001,checkpeoplesuc,null);
     	checkAc69(aac001,checkAc69suc,null);
     	jbcheckpeople(aac001,jbcheckpeoplesuc,null);
     	Countyearm(eac061,Countyearmsuc,null);
     }
     function checkAc69suc(response){
     	if(response.data == 1){
     		alert("该人员已经参加过折算业务,不能重复折算");
     		odin.reset();
     	}
     }
     function jbcheckpeoplesuc(response)
     {
     	if(response.data == 0){
     	alert("该人员没有参加居保,不能做折算业务");
     	odin.reset();}
     }
     
     function Countyearmsuc(response){
     }
       function doCount(){
       	var eac061=document.all.eac061.value;
       	if(eac061 == null || eac061 ==""){
       		alert("请先选择【折算年月】再进行计算");
       		return;
       	}
       	var aac001=document.all.aac001.value;
       	if(aac001 == null || aac001 ==""){
       		alert("必须选定人员!");
       		return;
       	}
       	var aac006=document.all.aac006.value;
       	calculateBenefit(aac001,eac061,aac006,findmoneysuc,null);
       	
       }
       function findmoneysuc(response){
   	document.all.eac061.value = response.data.eac061;
   	document.all.eic005.value = response.data.eic005;
   	document.all.eic014.value = response.data.eic014;
   	document.all.eac046.value = response.data.eic005+response.data.eic014;
   	document.all.aac180.value = response.data.aac180
   	eac046 =	document.all.eac046.value
   	if(eac046/response.data.aac180>=15){
   	document.all.aac179.value = 15;
   	}else if(eac046%response.data.aac180==0){
   		document.all.aac179.value = eac046/response.data.aac180;
   			}  else{
   					document.all.aac179.value = parseInt(eac046/response.data.aac180)+1
   					}
    	canSave=true;
       }
       function save(){
       		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
		if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		odin.submit(document.jbJobsecuritytransferForm,doSuccess,null);
       }
       
       function doSuccess(response){
       	alert("保存成功");
       	print(response.data);
    	odin.reset();
       }
             function print(aaz002){
      	if(confirm("是否打印？")){

			odin.billPrint("JX01010119","","aaz002 "+aaz002,true)	
		}
      }
       

