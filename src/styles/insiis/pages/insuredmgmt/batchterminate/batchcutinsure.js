          //////////////////校验单位的参保状态////////////////
          var aaz001;
	function checkUnitsInsuresState(response)
	{	
		aaz001=response.data.aaz001;
		             document.all.aab001_.value=response.data.aab001;
                document.all.aab004_.value=response.data.aab004;
		document.all.aaz001.value=aaz001;
    	if(aaz001!=""){    	
    	    checkUnitsInsureState(aaz001,checkOrgInsuresStateSuccess,checkOrgInsureStateFail);	 
    	}
	}
	/////////////////////校验单位的参保状态回调成功//////////////////////////
	function checkOrgInsuresStateSuccess(response){
		
		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.ezd001=response.data[i].ezd001;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aab033=response.data[i].aab033;	
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
  		if(document.all.impExcelFlag.checked==true)
	    	changeFlag();
	}
	//////////////////校验单位的参保状态回调失败///////////////////////////
	function checkOrgInsureStateFail(response){
		odin.showErrorMessage(response);
		//odin.reset();
	}
 
 

 
 
 
 
 
 
 
 
 
 

 
    //////////////////桌面清屏/////////////////
	 function clear()
	 {
       	odin.reset();	
	 } 
	 
	
     
       	////////////控制日期格式////////////
 function time(){
	var data=SysParam.opym;
	document.all.aae035_str.value=data;
}
     
      function checkaae035(){
      
 	var time = document.all.aae035_str.value;
     	var data=SysParam.opym;
     	if(parseFloat(time)>parseFloat(data)){
     		alert("变动时间大于经办时间");
     		document.all.aae035_str.value=data;
				return;
     	}
     	if(parseFloat(time)<parseFloat(data)){
     		var ab02Store=Ext.getCmp("ab02").store;
     		var ss=0;
  			for(var i=0;i<ab02Store.data.length;i++){
  				var aae140=ab02Store.data.itemAt(i).get("aae140");
  				var check=ab02Store.data.itemAt(i).get("check");
  				if((aae140=="10"||aae140=="11")&&check==true){
  					ss=1;
  					break;
  				}
  			}
  			if(ss==1){
  				　alert("变动时间小于经办时间会产生退费");
     			 document.all.checked.checked=true;
	   			 document.all.checked.value="1";
  			}
     	}
     	 var personStore=Ext.getCmp("ac01").store;
     	for(var i=0;i<personStore.data.length;i++){
				personStore.data.itemAt(i).set("aae035",time);
		}	
 }
       
      //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	  	  	var aac050=document.all.aac050.value;
	   var aae160="";
	   switch (aac050){
        case "05" : aae160="50";
        case "30" : aae160="301"
        break;
        default :   aae160="50";
        } 
	   odin.loadDataForSelectStore('aae160','AAE160',aac050,null);
	   odin.setSelectValue("aae160",aae160);
    }
    
    
         //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
     	if(aaz001==null){
     		alert("请先查询单位！");
     		odin.reset();
     		return;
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
			alert("没有减少的险种，请先勾选");
				odin.reset();
  			return false;
		}
     	
       var time = document.all.aae035_str.value;

		var gridData=readExcel("5");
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
				ac01Data[i].data.aae035=gridData[i][3];//变动日期
				ac01Data[i].data.aae160=gridData[i][4];//变动类型
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
        var ab02Json = odin.getGridJsonData("ab02");
        checkPersonBatchInsure(ac01Json,aaz001,time,checkPersonBatchInsureSuccess,checkfail);  
	 }
	 
	 function checkfail(response){
	 	odin.showErrorMessage(response);
		odin.reset();
	 }
	 
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=Ext.getCmp("ac01").store.data.itemAt(i).get('num');//序号
     		ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
	  		ac01Data[i].data.aac003=response.data[i].aac003;//姓名
	  		ac01Data[i].data.aae135=response.data[i].aae135;//身份证
	  		ac01Data[i].data.aae035=response.data[i].aae035;//变动日期
	  		ac01Data[i].data.aae160=response.data[i].aae160;//变动类型
  			ac01Data[i].data.error=response.data[i].error;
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
	  	if(aaz001=='' || aaz001==null){
	  		alert("请先做单位查询！");
	  		return;
	  	}
	  	 
     	var time = document.all.aae035_str.value;
		document.all.aae035.value =time	
     	var data=SysParam.opym;
     	if(time>data){
     		alert("变动时间大于经办时间");
				return;
     	}
     	
     	

     	
     	
    
     	
     	


     	odin.ext.getCmp('ac01').stopEditing(); 
      	odin.getGridJsonData("ac01"); 
     	var ab02Store=Ext.getCmp("ac01").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		if(ab02Store.data.length==0){
  			alert("没有减少的险种，请不要点击保存");
  			return false;
  		}
  			var aa=false;
		for(i=0;i<ab02Store.data.length; i++){
			if(ab02Store.data.itemAt(i).get("check")!=null && ab02Store.data.itemAt(i).get("check")!=false && ab02Store.data.itemAt(i).get("check")!="0"){
				aa=true;
				break;
			}
		}
		if(aa==false){
			alert("没有减少的人员，请不要点击保存");
  			return false;
		}
     	
     	odin.submit(document.batchcutinsure_wanghForm,saveSuccess,failfun);
     }
     
     ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');
		
		var addStore = Ext.getCmp('ac01').store;	
		var listData = new Array();  
		var j=0; 
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == false){
				listData[j]={};		
				listData[j].num=addStore.data.itemAt(i).get('num');	
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].aae035=addStore.data.itemAt(i).get('aae035');
				listData[j].aae035=addStore.data.itemAt(i).get('error');
				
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
		//odin.reset();
	}
	
   
   function query(){}
      function compute(){}
      
      
       /////////////////////选中标记///////////////////////////	
    var num=1;
    function changeFlag(){
    	var aab033=document.all.aab033.value;
    	if(aab033=='' || aab033==null){
	 		alert("请先填写征收方式！");
	 		 odin.reset();
	 		 return;
	 	}
       num++;
	   if(num%2==0){
	      document.all.checkFlag.value=true;
	      if(aaz001!=""){
	      	
	      	//findMedOrg();
	      	
	      	
	         getPersonInfoByAaz001(aaz001,PersonBatchInsureSuccess,getPersonInfoFail);
	      }
	      return;
	   }else{
	   	  document.all.checkFlag.value=false;
	   	  var ac01Store=Ext.getCmp("ac01").store;
	   	  ac01Store.removeAll();
	   }
    } 
 
function getPersonInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
}

function findMedOrg(){
	var momdto = {};
	momdto.aaz001 = document.all.aaz001.value;
	var hql="select distinct b.aac001,a.aac003,a.aae135,a.eac001,a.aac004,a.aac006,a.aac007,a.aac009,a.aac012 from ac01 a,ac20 b,ac02 c "
						+ "where  b.aac031 in ('1','2') and c.aac008='1' "
						+"and a.aac001=b.aac001 and b.aaz159=c.aaz159 and b.aaz001="+ momdto.aaz001  ;
 	sql = hql ;
 	var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('ac01', params);
    

}

	 
	   /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function PersonBatchInsureSuccess(response){
	 	var time1=document.all.aae035_str.value;
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=true;
            ac01Data[i].data.num=i;//序号
     		ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
	  		ac01Data[i].data.aac003=response.data[i].aac003;//姓名
	  		ac01Data[i].data.aae135=response.data[i].aae135;//身份证
	  		ac01Data[i].data.aae035=time1;//变动日期
  			ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
      
      
       function checkBoxClick(rowIndex,colIndex,dataIndex,grid){

		var aae140=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aae140");
		var check=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("check");
		var ezd001=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("ezd001");
		var aaz289=Ext.getCmp(grid).store.data.itemAt(rowIndex).get("aaz289");
		var personStore=Ext.getCmp("ab02").store;
		if((aae140=="20" || aae140=="21")&&(check==true)){
			
			if(aae140=="21")
			for(var i=0;i<personStore.data.length;i++){
				var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
				if(aae140_next=="20"){
					Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
				}
			}	
		
						if(aae140=="20"){
							if(ezd001=="29"){
			    					for(var j=0;j<personStore.data.length;j++){
										var aae140_next=personStore.data.itemAt(j).get('aae140');
										var aaz289_next=personStore.data.itemAt(j).get('aaz289');
										if(aae140_next=="21" &&aaz289_next==2102){
											personStore.data.itemAt(j).set("check",true);
										}
				    				}
			    				}else if(ezd001=="20"||ezd001=="24"){
			    					for(var j=0;j<personStore.data.length;j++){
										var aae140_next=personStore.data.itemAt(j).get('aae140');
										var aaz289_next=personStore.data.itemAt(j).get('aaz289');
										if(aae140_next=="21" &&aaz289_next==2101){
											personStore.data.itemAt(j).set("check",true);
										}
				    				}
			    				}else if(aaz289=="2011"){
			    					for(var j=0;j<personStore.data.length;j++){
										var aae140_next=personStore.data.itemAt(j).get('aae140');
										var aaz289_next=personStore.data.itemAt(j).get('aaz289');
										if(aae140_next=="21" &&aaz289_next==2012){
											personStore.data.itemAt(j).set("check",true);
										}
				    				}
			    				}
						}
								
			
			
			
			
			
		}else if((aae140=="20" || aae140=="21")&&(check==false)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="21"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
					}
				}
				
				
				if(aae140=="20"){
							if(ezd001=="29"){
			    					for(var j=0;j<personStore.data.length;j++){
										var aae140_next=personStore.data.itemAt(j).get('aae140');
										var aaz289_next=personStore.data.itemAt(j).get('aaz289');
										if(aae140_next=="21" &&aaz289_next==2102){
											personStore.data.itemAt(j).set("check",false);
										}
				    				}
			    				}else if(ezd001=="20"||ezd001=="24"){
			    					for(var j=0;j<personStore.data.length;j++){
										var aae140_next=personStore.data.itemAt(j).get('aae140');
										var aaz289_next=personStore.data.itemAt(j).get('aaz289');
										if(aae140_next=="21" &&aaz289_next==2101){
											personStore.data.itemAt(j).set("check",false);
										}
				    				}
			    				}else if(aaz289=="2011"){
			    					for(var j=0;j<personStore.data.length;j++){
										var aae140_next=personStore.data.itemAt(j).get('aae140');
										var aaz289_next=personStore.data.itemAt(j).get('aaz289');
										if(aae140_next=="21" &&aaz289_next==2012){
											personStore.data.itemAt(j).set("check",false);
										}
				    				}
			    				}
						}
		}else if((aae140=="10" || aae140=="11")&&(check==true)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",true);
					}
				}
		}else if((aae140=="10" || aae140=="11")&&(check==false)){
				for(var i=0;i<personStore.data.length;i++){
					var aae140_next=Ext.getCmp("ab02").store.data.itemAt(i).get('aae140');
					if(aae140_next=="30"||aae140_next=="40"||aae140_next=="50"){
						Ext.getCmp("ab02").store.data.itemAt(i).set("check",false);
					}
				}
		}
		
    }
    
    var fileNameSim = "";
	var sheetNameSim ="";
	var querySQLSim = "";
    function excelOrgEmployee(){   
     	var aab001=document.all.aab001.value;
     	var aab004=document.all.aab004.value;
     	fileNameSim="("+aab001+")";
     	sheetNameSim="("+aab001+")";
     	var aaz001=document.all.aaz001.value;
     	if(aaz001!=null&&aaz001!='')
     	{
 				
	 				
	 			querySQLSim="select rownum as "+'"序号"'+",aae135 "+'"身份证号"'+",aac003 "+'"姓名" '+
	 			",aac009 "+'"户籍" '+",'' "+'"参保年月" '+",aic020 "+'"缴费基数"'+",aac013 "+'"用工性质" '+
	 			" from  (select a.aae135,a.aac003,a.aac009,sum(a.aic020) aic020, a.aac013 from " +
	 			" (select  a.aae135,a.aac003,a.aac009,decode(b.aae140,'10',b.aic020,'11',b.aic020,0) aic020,decode(a.aac009,'11','2','12','2','21','3','22','3',null) aac013 " +
	 			" from ac01 a,ac20 b" +
	 			" where a.aac001=b.aac001 and b.aac031 in ('1','2') and b.aaz001="+aaz001+" ) a group by a.aae135,a.aac003,a.aac009,a.aac013)";
	 			
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
     	}
     	else
 		{
 			alert('请先选择单位');
 			return false;
 		}
    }
    
    function expExcelData(){
		expExcel("ac01");	
     }

