  	  var aac001;
  	function checkPersonInfo(record){
  		var ac01Store=Ext.getCmp("list1").store;
		ac01Store.removeAll();
		var ac02Store=Ext.getCmp("list2").store;
		ac02Store.removeAll();
		var ac03Store=Ext.getCmp("list3").store;
		ac03Store.removeAll();
  	
    	aac001=record.aac001;
    	document.all.aac003.value=record.aac003;
    	if(aac001!=null&&aac001!=""){
    		document.all.aac001.value=aac001;
	  		document.all.eac001.value=record.eac001;
			getPersonJbInfo(aac001,findInfoSuccess,null); 
			checkAc43Aae140(aac001,"13",checkAc43Aae140Success,null);
			checkTreadeRepead(aac001,checkTreadeRepeadSecc,null);
    	}
  	
  	}
  	function checkTreadeRepeadSecc(response){
  	 if(response.data=="该人员在享受工伤遗属待遇,企业供养遗属和事业供养遗属待遇,此三种待遇和被征地养老不可叠加享受"){
  	 alert("该人员在享受工伤遗属待遇、企业供养遗属和事业供养遗属待遇，此三种待遇和被征地养老不可叠加享受");
  	 odin.reset();
  	 }
  	}
    function checkAc43Aae140Success(response){
  			if(response.data==1){
  				alert("被征地已经参保了");
  				odin.reset();
  			}
  }	
  	
 function findInfoSuccess(response){
  	odin.setSelectValue('aab301',response.data.aab301);
	 		odin.loadDataForSelectStore('eab009','EAB009',response.data.aab301,null,true);
	 		odin.setSelectValue('eab009',response.data.eab009);
	 		odin.loadDataForSelectStore('eab030','EAB030',response.data.eab009,null,true);
	 		odin.setSelectValue('eab030',response.data.eab030);
  }
  
  var aaz001
  function getUnitsInsureInfo(response){
	 var addStore2 = Ext.getCmp('list1').store;
    	 addStore2.removeAll();
     	
     	aaz001=response.data.aaz001;
        document.all.aab001.value=response.data.aab001;
        document.all.aab004.value=response.data.aab004;
             document.all.aab001_1.value=response.data.aab001;
                  document.all.eab001_1.value=response.data.eab001;
        document.all.aaz001_1.value=response.data.aaz001;
            if(aaz001=='' || aaz001==null){
        	alert("请先填写单位！");
        	return;
        }
        checkaaz001_bzd(aaz001,checkSuccess,null);
  }
  	
  	
   function checkSuccess(response){
   		var eab026=response.data.eab026;
   		if(eab026=="1"){
   			alert("输入的单位已经注销！");
   			return;
   		}
   		var eab014=response.data.eab014;
   		if(eab014!="3"){
   			alert("该单位不是被征地单位");
   		}else{
   			var eac066=document.all.eac066.value;
   			var time = document.all.aae035_str.value;
			var aae035=time.substring(0, 4) + time.substring(5,7) ;	
   			getUnits(aaz001,eac066,aae035,getUnitsSuccess,null); 
   		}
}	

function getUnitsSuccess(response){
   	if(response.data!=null){
   		var addStore = Ext.getCmp('list1').store;
			var addData = Array(response.data.length);
			var i;
			for (i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.check=false;
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.eac086 = response.data[i].eac086;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.aab033 = response.data[i].aab033;
				addData[i].data.ezd001 = response.data[i].ezd001;
				addData[i].data.aae180_upper = response.data[i].aae180_upper;
				addData[i].data.aae180_lower = response.data[i].aae180_lower;
			}
			addStore.removeAll();
			addStore.add(addData);
			
   	}else{
   		alert("该单位未参加险种");
   		return false;
   	}	
}





  function checkaae035(){
 		var time = document.all.aae035_str.value;
 		var time1=time.replace(/\s|\-/g, "");//去掉所有空格及"-"
     	var data=SysParam.opym;
     	if(time1>data){
     		alert("变动时间大于经办时间");
     		document.all.aae035_str.value=data;
				return;
     	}else{
     		document.all.aae035_str.value=time1;
     		document.all.aae035.value=time1;
     	}
 }

  	////////////控制日期格式////////////
 function time(){
	var data=SysParam.opym;
	document.all.aae035_str.value=data;
	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
}

 //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  var aac050=document.all.aac050.value;
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
		if(aac050=="01"){
		   odin.setSelectValue("aae160",'10');
		}else{
		   odin.setSelectValue("aae160",'20');
		}
    }
    
     function seteaa082(){
    	var data=SysParam.opym;
		document.all.eaa083.value=data;
    }
    
    function checkeaa082(){
    	var eaa082=document.all.eaa082.value;
    	var eaa083=document.all.eaa083.value;
    	var data=SysParam.opym;
		var time=data;
    	if(eaa082>time){
    		alert("开始年月不能大于当前年月");
    		document.all.eaa082.value=time;
    		return ;
    	}
    	if(eaa083!=''){
    		if(eaa082>eaa083){
    			alert("开始年月不能大于结束年月");
    			document.all.eaa083.value='';
    			return ;
    		}
    	}
    }
    
    function checkeaa083(){
    	var eaa083=document.all.eaa083.value;
    	var eaa082=document.all.eaa082.value;
    	if(eaa083<eaa082){
    		alert("结束年月不能小于开始年月");
    		document.all.eaa083.value='';
    		return ;
    	}
    }
    
function getEab009(){
   	var eab009,eab030;
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }

function getEab030(){
	var eab030;
	var eab009=document.all.eab009.value;
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

function clear(){
     odin.reset();
}
     
function query(){}
     
function compute(){}
     
     //在职导盘
    function excuteExcel(){
      	if(aaz001==null||aaz001==""){
      		alert("请先填写单位再导盘");
      		return false;
      	}
     	var aaa121 = document.all.aaa121.value;
     	var eac070=document.all.eac070.value;
     	if(eac070=="0"){
     		 Ext.getCmp('list2').show();
		 	 Ext.getCmp('list3').hide();
     		var gridData=readExcel("10");
	 		var list2Store=Ext.getCmp("list2").store;
	  		var list2Data=new Array();
	        if(gridData!=null){
		  		for(var i=0;i<gridData.length;i++){
		  			list2Data[i]=new Ext.data.Record({}); 
		            list2Data[i].data.check=true;
		  			list2Data[i].data.num=gridData[i][0];//序号
		  			list2Data[i].data.aae135=gridData[i][1];//身份证
	                list2Data[i].data.aac003=gridData[i][2];//姓名
	                list2Data[i].data.eaa082=gridData[i][3];//开始时间	
		  		    list2Data[i].data.eaa083=gridData[i][4];//结束时间 	
		  			list2Data[i].data.aab301=gridData[i][5];//区
		  			list2Data[i].data.eab009=gridData[i][6];//乡镇
		  			list2Data[i].data.eab030=gridData[i][7];//村社区
		  			list2Data[i].data.aac009=gridData[i][8];//户籍
		  			list2Data[i].data.eac101=gridData[i][9];//联系方式
		  		}  		
		  		list2Store.removeAll();
		  		list2Store.add(list2Data); 
	        }
	        var list2Json = odin.getGridJsonData("list2"); 
	        checkPersonBatchInsureInfo(list2Json,aaa121,checkPersonBatchInsureSuccess,null);  
     	}else{
     		 Ext.getCmp('list2').hide();
		 	Ext.getCmp('list3').show();
     		excuteExcel2();
     	}
     		
		
     }
     
     		 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("list2").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
			ac01Data[i] = new Ext.data.Record(response.data[i]);
            ac01Data[i].data.aac001=response.data[i].aac001;
            ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
  			ac01Data[i].data.error=response.data[i].error;
  			if(response.data[i].aac009==null||response.data[i].aac009==""){
  				ac01Data[i].data.aac009="11";
  			}
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
     
     //退休导盘
     function excuteExcel2(){
      	if(aaz001==null||aaz001==""){
      		alert("请先填写单位再导盘");
      		return false;
      	}
     	var aaa121 = document.all.aaa121.value;
		var gridData=readExcel("20");
 		var list3Store=Ext.getCmp("list3").store;
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  		if(gridData[i][1]==null||gridData[i][1]==''){
	  		continue;	  		}
	  			listData[i]=new Ext.data.Record({}); 
	  			listData[i].data.check=true; 
	  			listData[i].data.num=gridData[i][0];//序号
	  			listData[i].data.aae135=gridData[i][1];//身份证
                listData[i].data.aac003=gridData[i][2];//姓名
	  			listData[i].data.aac004=gridData[i][3];//性别
	  			listData[i].data.aae030=gridData[i][4];//开始缴费时间
	  			listData[i].data.aae031=gridData[i][5];// 截至缴费时间
	  			listData[i].data.eic022=gridData[i][6];// 累计缴费年限
	  			listData[i].data.eic019= gridData[i][7];// 缴费类型
	  			listData[i].data.eab009=gridData[i][8];// 街道
	  			listData[i].data.aae006=gridData[i][9];// 家庭地址
	  			listData[i].data.aae007=gridData[i][10];// 邮编
	  			listData[i].data.aae005=gridData[i][11];// 电话
	  			listData[i].data.aab001=gridData[i][12];// 单位编号
	  			listData[i].data.jfje=gridData[i][13];// 缴费金额
	  			listData[i].data.jfsj=gridData[i][14];// 缴费时间  			
	  			listData[i].data.aic162=gridData[i][15];//退休时间		
	  			listData[i].data.ffje=gridData[i][16];//发放金额	  			
	  			listData[i].data.eac063=gridData[i][17];//补发金额
	  				//	listData[i].data.eac069=gridData[i][17];
	  			listData[i].data.aae008=gridData[i][18];//银行行号
	  			listData[i].data.aae010=gridData[i][19];//银行账号 
	  		}  		
	  		list3Store.removeAll();
	  		list3Store.add(listData); 
        }
        var list3Json = odin.getGridJsonData("list3");
        checkTXBatchInsureInfo(list3Json,aaa121,checkTXBatchInsureSuccess,null);  
     }
     
     function checkTXBatchInsureSuccess(response){
     	var ac01Store=Ext.getCmp("list3").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
			ac01Data[i] = new Ext.data.Record(response.data[i]);
            ac01Data[i].data.aac001=response.data[i].aac001;
            ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
           	ac01Data[i].data.jfsj=response.data[i].jfsj.replace(/\s|\-/g, "");
           	ac01Data[i].data.aic162=response.data[i].aic162.replace(/\s|\-/g, "");
           	ac01Data[i].data.aac002=response.data[i].aac002;
  			ac01Data[i].data.errorMessage=response.data[i].error;
  			ac01Data[i].data.aae008=response.data[i].aae008;
  			ac01Data[i].data.aae010=response.data[i].aae010;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 
     }
     

     
     //保存
     function save(){
     	var time = document.all.aae035_str.value;
		document.all.aae035.value =time.replace(/\s|\-/g, "");//去掉所有空格及"-";			
     	var aae035_time=time.replace(/\s|\-/g, "");//去掉所有空格及"-";	
     	var data=SysParam.opym;
     	if(aae035_time>data){
     		alert("变动时间大于经办时间");
				return;
     	}
     	var aac001 = document.all.aac001.value;
     	if(aac001!=null&&aac001!=""){
     		var timebegin=document.all.eaa082.value;
     			var timeend=document.all.eaa083.value;
     			if((timebegin==""||timebegin==null) || (timeend==""||timeend==null)){
     				alert("要输入被征地的开始时间和结束时间");
     				return false;
     			}
     	}
     	
     	
     
	     
     	var ab02Store=Ext.getCmp("list1").store;
     	if(ab02Store.data.length==0 ){
  			alert("没有增加的险种，请不要点击保存");
  			return false;
  		}else{
  			var s=0;
  			for(var i=0;i<ab02Store.data.length;i++){
  				var check=ab02Store.data.itemAt(i).get("check");
  				if(check==true){
  					s=1;
  					break;
  				}
  			}
  			if(s==0){
  				alert("没有勾选要参加的险种，请不要点击保存");
  				return false;
  			}
  		}
  		
  		
  				odin.ext.getCmp('list2').stopEditing(); 
	      	odin.getGridJsonData("list2"); 
	      	
	      	odin.ext.getCmp('list3').stopEditing(); 
	      	odin.getGridJsonData("list3");
     
	      	
	     odin.ext.getCmp('list1').stopEditing(); 
	     odin.getGridJsonData("list1");
  		odin.submit(document.landlessInsure_wanghForm,saveSucc,saveFail);
  		
     }
     
     function saveFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
   
	
	function changeEac070(){
		var eac070=document.all.eac070.value;
     	if(eac070=="0"){
     		 Ext.getCmp('list2').show();
		 	Ext.getCmp('list3').hide();
     	}else if(eac070=="2"){
     		 Ext.getCmp('list2').hide();
		 	Ext.getCmp('list3').show();
     	}
	}
	
	 function saveSucc(response){
		odin.alert('保存成功');
		sele(response.data.opseno,seleSucc,null); 
		var eac070=document.all.eac070.value;
     	if(eac070=="0"){
     			var addStore = Ext.getCmp('list2').store;
				var listData = new Array();  
				var j=0; 
				for(var i=0; i<addStore.data.length;i++){
					var check = addStore.data.itemAt(i).get('check');
					if(check == false){
						listData[j]={};		
						listData[j].check=addStore.data.itemAt(i).get('check');		
						listData[j].num=addStore.data.itemAt(i).get('num');	
						listData[j].aac001=addStore.data.itemAt(i).get('aac001');
						listData[j].aac003=addStore.data.itemAt(i).get('aac003');
						listData[j].aae135=addStore.data.itemAt(i).get('aae135');					
						listData[j].aab301=addStore.data.itemAt(i).get('aab301');
						listData[j].eab009=addStore.data.itemAt(i).get('eab009');
						listData[j].eab030=addStore.data.itemAt(i).get('eab030');
						listData[j].aac009=addStore.data.itemAt(i).get('aac009');
						listData[j].aac013=addStore.data.itemAt(i).get('aac013');
						listData[j].error=addStore.data.itemAt(i).get('error');
						listData[j].eac101=addStore.data.itemAt(i).get('eac101');
						listData[j].aae006=addStore.data.itemAt(i).get('eaa082');
						listData[j].aic020=addStore.data.itemAt(i).get('eaa083');			
						j++;
					   }	
				}
		     	var addData = Array(j);
				for (var i = 0; i < j; i++) {
					addData[i] = new Ext.data.Record(listData[i]);
				}	
		    	addStore.removeAll();
		  		addStore.add(addData);
		  		
		  		var ac01Store = Ext.getCmp('list2').store;	
		  		if(ac01Store.data.length==0){
		  			odin.reset();	
		  		}
     	}else if(eac070=="2"){
     		var addStore = Ext.getCmp('list3').store;
				var listData = new Array();  
				var j=0; 
				for(var i=0; i<addStore.data.length;i++){
					var check = addStore.data.itemAt(i).get('check');
					var aac002 = addStore.data.itemAt(i).get('aac002');
					if(check == false||(aac002=="1"||aac002==1)){
						listData[j]={};		
						listData[j].check=addStore.data.itemAt(i).get('check');	
						listData[j].num=addStore.data.itemAt(i).get('num');		
						listData[j].aac001=addStore.data.itemAt(i).get('aac001');
						listData[j].aac003=addStore.data.itemAt(i).get('aac003');
						listData[j].aae135=addStore.data.itemAt(i).get('aae135');					
						listData[j].aac004=addStore.data.itemAt(i).get('aac004');
						listData[j].aae030=addStore.data.itemAt(i).get('aae030');
						listData[j].aae031=addStore.data.itemAt(i).get('aae031');
						listData[j].eic022=addStore.data.itemAt(i).get('eic022');
						listData[j].eic019=addStore.data.itemAt(i).get('eic019');
						listData[j].eab009=addStore.data.itemAt(i).get('eab009');
						listData[j].aae006=addStore.data.itemAt(i).get('aae006');
						listData[j].aae007=addStore.data.itemAt(i).get('aae007');
						listData[j].aae005=addStore.data.itemAt(i).get('aae005');		
						listData[j].aab001=addStore.data.itemAt(i).get('aab001');
						listData[j].jfje=addStore.data.itemAt(i).get('jfje');
						listData[j].jfsj=addStore.data.itemAt(i).get('jfsj');
						listData[j].aic162=addStore.data.itemAt(i).get('aic162');	
						listData[j].ffje=addStore.data.itemAt(i).get('ffje');
						listData[j].eac063=addStore.data.itemAt(i).get('eac063');
						//listData[j].eac069=addStore.data.itemAt(i).get('eac069');
						listData[j].aae008=addStore.data.itemAt(i).get('aae008');
						listData[j].aae010=addStore.data.itemAt(i).get('aae010');	
						listData[j].errorMessage=addStore.data.itemAt(i).get('errorMessage');	
						j++;
					   }	
				}
		     	var addData = Array(j);
				for (var i = 0; i < j; i++) {
					addData[i] = new Ext.data.Record(listData[i]);
				}	
		    	addStore.removeAll();
		  		addStore.add(addData);
		  		
		  		var ac01Store = Ext.getCmp('list3').store;
		  		if(ac01Store.data.length==0){
		  			odin.reset();	
		  		}
     	}  	
	}
	function seleSucc(response){
	if(response.data!='交易成功'&&!response.data.match('全民参保【交易成功】持卡库*')&&response.data!=''&&response.data!='此字段变更不发起交易'&&response.data!=null)
	alert(response.data);
	}
	     //在职失败导出
     function expExcelData1(){
     	
     }
     
      //退休失败导出
     function expExcelData2(){
		expExcel("list3");	
     }

