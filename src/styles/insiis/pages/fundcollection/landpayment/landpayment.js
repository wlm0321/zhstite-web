
	var birth=0;
	var today=0;
	var aac001;
	var saveflag=false;
	//清空操作
	function reset(){
		odin.reset();
	}

	function query(){
		search();
	}
	function clear(){
		reset();
	}
	function compute(){
		if(document.all.ybbj.value=="1"){
			saveflag=true;
			var aae001=document.all.aae001.value;
			checkPersonInsureInfo(aac001,"A20062",0,0,SysParam.opym,aae001,checkPersonBatchInsureSuccess,null);  	

		}else{
			oidn.alert("医保补缴标记还是不补请修改补缴标记");
			return;
		}
	}
	
	function checkPersonBatchInsureSuccess(response){
		var grid2Store = odin.ext.getCmp("grid").store;
		var grid2Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid2Data[i] = new odin.ext.data.Record({});
  			grid2Data[i].data.aac001=aac001;
			grid2Data[i].data.eac070=response.data[i].eac070;
			grid2Data[i].data.aic162=response.data[i].aic162;
			grid2Data[i].data.aic002=response.data[i].aic002;
			grid2Data[i].data.aic010=response.data[i].aic010;
			grid2Data[i].data.aic003=response.data[i].aic003;
			grid2Data[i].data.aic011=response.data[i].aic011;
			grid2Data[i].data.aae002=response.data[i].aae002;
			grid2Data[i].data.aic001=response.data[i].aic001;
  		}  		
  		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
  		
	}
	
	
	
	function setYbbj(){
		if(document.all.ybbj.value=="1"){
			compute();
		}
	}


	
	//获取该人员的汇总方式
	function getEab014Success(response){
		if(response.data='0'){
			odin.setSelectValue('eaz133',"1");
		}else{
			odin.setSelectValue('eaz133',"2");
		}
		odin.setSelectValue('eaz133',"2");
	}
	
	
	
	//获取个人信息
	function findPersonInfo(response){
    	 aac001 = response.aac001;
    	 document.all.eac001.value=response.eac001;
    	 document.all.aae135.value=response.aae135;
    	 checkAac001Ac45(aac001,checkAac001Ac45Success,findUnitsFail);
    	 checkAaz001(aac001,checkAaz001Success,null);
    	 checkAac001(aac001,checkAac001Success,null);
    	 document.all.aac001.value=aac001;
    	 document.all.aac003.value = response.aac003;
    	 var aac006= response.aac006;
    	 //birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
  		  birth=parseFloat(aac006.toString().substring(0,4));
  		// today=parseFloat(2011*12*30+12*30+31+1);
  		if(2018-birth-60<=0){///////////////////////////////////////////////////2018年退休
  			document.all.aaa116.value=0;
  		}else{
  		
  		  // var	year=parseInt((today-birth-60*12*30)/360);
  		  // var  yue	=(today-birth-60*12*30)%360;
  		  var yue=2018-birth-60;
  		   if(yue>10){
  		   	yue=10;
  		   }
  		   document.all.aaa116.value=1-yue*0.05;
  		   var aaa116=1-yue*0.05;
  		   odin.alert("该人员到了退休年龄60，需要打折"+aaa116);
  			
  		}
  		nongbao(aac001,nongbaoSucc,null);
  		setYbbj();
 
	}
	function nongbaoSucc(response){
		 if(response.data!=null&&response.data!=null){
		 	//alert(response.data);
		 }
	}
	 function findUnitsFail(response){
        odin.showErrorMessage(response);
 //       odin.reset();
    }
	
	
	function checkAac001Ac45Success(response){
		if(!response.data){
			//odin.confirm("已做过12000补缴！",check10);
		}
	}
	
	
	
	function checkAaz001Success(response){
		if(!response.data){
			odin.confirm("是93年前的土征人员不能再该模块中输入,清空！",check10);
		}
	}
	
	function checkAac001Success(response){
		if(!response.data){
			//odin.confirm("城乡居保险种要求先退保,清空！",check10);
		}
	}

	function check10(btn){
		if(btn=="ok"){
			clear();
		}else{
			clear();
		}
	}
	
	
	
	
	
	
	//设置征收方式
	function setAab033(){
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
	
	



	
	//保存补缴申请
	function save(){
		odin.ext.getCmp('grid').stopEditing(); 
      		odin.getGridJsonData("grid"); 
		
		odin.submit(landpayment_whForm, saveSuccess, null);
	}
	var sno=null;		
	//保存成功
	function saveSuccess(rm){
		sno=rm.data;
		//alert(sno);
    	odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
	}
	function doOtherSucc(btn)
	{
		
		if(btn=="ok"){	
			checkAc38Info(aac001, checkAc38InfoSuess,null); 
		}else{
			odin.reset();
		}
   	
	}
	
	
	
	function checkAc38InfoSuess(response){
			if(response.data=="1"){
				odin.confirm("该人有居保的抵扣数据,是否打印个人和业务单据",doOtherInfo,"提示");
			}else if(response.data=="2"){
				odin.alert("该人有土征2000/8000的抵扣数据,是否打印个人和业务单据",doOtherInfo,"提示");
			}else{
//				odin.billPrint("0101900000","","sno "+sno,true);//财务
				//odin.billPrint("0101900001","","sno "+sno,true);//业务
     			//odin.billPrint("0101900002","","sno "+sno,true);//个人
				//odin.billPrint("0101900003","","sno "+sno,true);//财政
				odin.reset();
			}
   }
	
	
	
function doOtherInfo(btn)
	{
		
		if(btn=="ok"){	
			odin.billPrint("0101900001","","sno "+sno,true);//业务
			odin.billPrint("0101900002","","sno "+sno,true);//个人
		}
		odin.reset();
   	
	}
	

