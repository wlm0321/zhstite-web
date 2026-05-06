
	var aaz001=null;
	var aae140=null;
	function getInsureInfo(response){
	  aaz001=response.data.aaz001;
	  getInsureType(aaz001,getInsureInfoSuccess,getInsureTypeFail);
	}
	function orgSearch(){
	var rs=OrgIntelligentSearch();
   	getInsureInfo(rs);
	}
	function getInsureInfoSuccess(response){
	     odin.reSetSelectData('aae140',response.data); 
		 odin.setSelectValue('aae140',response.data[0].key);
		 aae140=response.data[0].key;
	     var ab02Store=Ext.getCmp("ab02").store;
		 ab02Store.removeAll();
	}
	function getInsureTypeFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	///////////////////查询参保该险种的人员信息////////////
	 function query(response){
		 aae140=document.all.aae140.value;
		 if(aae140!=""&&aaz001!=""){
		 	getPersonInfo(aae140,aaz001,getPersonInfoSuccess,null);
		 	document.all.aaz001.value=aaz001;
		 } 
	}
	function getPersonInfoSuccess(response){
	     var ab02Store=Ext.getCmp("ab02").store;
	  	 var ab02Data=new Array(response.data.length);
	  	 aae140=document.all.aae140.value;
	  	 for(var i=0;i<response.data.length;i++){
	  			ab02Data[i]=new Ext.data.Record({});	     
	  			ab02Data[i].data.check=true;	
	  			ab02Data[i].data.aae140=aae140;
	  			ab02Data[i].data.aac003=response.data[i].aac003;
	  		    ab02Data[i].data.aae135=response.data[i].aae135;
	  		    ab02Data[i].data.aac001=response.data[i].aac001;
	  		    ab02Data[i].data.aae030=response.data[i].aae030;
	  		 	ab02Data[i].data.aae180=response.data[i].aae180;
	  		 	ab02Data[i].data.aaz289=response.data[i].aaz289;
	  		 	ab02Data[i].data.aac001=response.data[i].aac001;
	  		 	ab02Data[i].data.aaz157=response.data[i].aaz157;	
	  		 	ab02Data[i].data.aab033=response.data[i].aab033;				
	  		}       			
	  		ab02Store.removeAll();
	  		ab02Store.add(ab02Data);  		
	
	}
	    //////////////////桌面清屏/////////////////
		function clear(){
	       	odin.reset();	
		}
	   //////////////////根据变动类型过滤变动原因////////////////////
		function filterAae160(){
		   var aac050=document.all.aac050.value;
		   var aae160="";
		   var filter = "";
		   switch (aac050){
	        case "21" : filter="aaa102>210 and aaa102<220";
	        break; 
	        case "22" : filter="aaa102>220 and aaa102<230";
	        break;
	        case "23" : filter="aaa102>230 and aaa102<240";
	        break;
	        case "24" : filter="aaa102>240 and aaa102<250";
	        break;        
	        default :   filter="aaa102>250 and aaa102<260";
	        }  
		   odin.loadDataForSelectStore('aae160','AAE160',null,filter);
		   odin.setSelectValue("aae160",aae160);
		}
		//////////////////过滤征缴费率////////////////////
		function filterAaz289()
		{
		     var aae140=document.all.aae140.value;
		     var aaz289="";
			 odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null);
	         odin.setSelectValue("aaz289",aaz289);
		}
		function filterAaz289_grid(e){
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
		    if(field == 'aaz289'){
	           odin.loadDataForSelectStore('aaz289_filter','AAZ289',aae140,null);
	        }      
	    } 
	    ///////////////////////人员险种批量减少//////
	    function save(){
	    odin.ext.getCmp('ab02').stopEditing(); 
	   	odin.getGridJsonData("ab02");  
	   	odin.msg="批量减少中.....";       
	    odin.submit(document.batchInsureTerminateForm,saveSuccess,null); 
	    }
	    function saveSuccess(){
	    odin.alert("保存成功",doOther);
	    }
	    function doOther(){
	       odin.reset();	
	    }
	    function compute(){}    
	    
	    ///////////////////变动时间赋值////////////////////
	    function insertAae035(){
	       var aae035=""+SysParam.opym;
	       var mm=aae035.substr(4,2);
	       var yy=aae035.substr(0,4);
	       //alert(aae035   +   "，该月最后一天是"   +   date.toLocaleDateString()); 
	       if(mm=='01'){
	       	  yy=yy-1;
	       	  mm="12";
	       }else{
	       	  mm=mm-1;
	       	  if(mm<10){
	       	  	mm="0"+mm;
	       	  }	  
	       } 
	       var date=Date.parseDate(''+yy+''+mm,'Ym'); 
	       date.setMonth(date.getMonth()+1);   
	       date.setDate(0);
	       var time=yy+"-"+mm+'-'+date.getDate();
	       document.all.aae035.value=time;
	    }
	    ///////////////////变动时间的修改////////////////////////
	    function changeAae035(obj){
	    	var opym=SysParam.opym;
	    	var aae035=document.all.aae035.value;
	    	if(controlDate(obj,aae035.length)==false){
	    		document.all.aae035.value="";
	    		return false;
	    	}
	        aae035=document.all.aae035.value;
	  	    aae035=aae035.substr(0,4)+aae035.substr(5,2);
	  	    if(parseInt(aae035)>parseInt(opym)){
		    	alert("缴费截止日期不能大于业务期");
		    	document.all.aae035.value="";
		    	return false;
		    }  	    	
	    }
	    
		function excuteExcel(){
			var aaz001=document.all.aaz001.value;
			if(aaz001==""){
				alert("做人员险种批量减少时先查找单位信息");
				odin.reset();
			}
			var gridData=readExcel("2");
	 		var ab02Store=Ext.getCmp("ab02").store;
	  		var ab02Data=new Array();
	  		var date=new Date();
	        if(gridData!=null){
		  		for(var i=1;i<gridData.length;i++){
		  			ab02Data[i-1]=new Ext.data.Record({}); 
		            ab02Data[i-1].data.check=true;
	                ab02Data[i-1].data.aac003=gridData[i][0];//姓名
		  			ab02Data[i-1].data.aae135=gridData[i][1];//身份证
		  		}  		
		  		ab02Store.removeAll();
		  		ab02Store.add(ab02Data); 
	        }
	        odin.getGridJsonData("ab02"); 
	        var ab02Data=document.all.ab02Data.value;
	        var aae140=document.all.aae140.value;
	        var aaz001=document.all.aaz001.value;
	        checkPersonBatchInsure(ab02Data,aae140,aaz001,checkPersonBatchInsureSuccess,checkPersonBatchInsureFail,true,true);	
		}	
		///////////////////////盘片导入后后台获取人员ID成功///////////////////////////
		function checkPersonBatchInsureSuccess(response){
			var aae140=document.all.aae140.value; 
	  	    var ab02Store=Ext.getCmp("ab02").store;
	  		var ab02Data=new Array(response.data.length);
		  	for(var i=0;i<response.data.length;i++){
	  			ab02Data[i]=new Ext.data.Record({});	     
	  			ab02Data[i].data.check=response.data[i].check;	
	  			ab02Data[i].data.aae140=aae140;
	  		    ab02Data[i].data.aae135=response.data[i].aae135;
	  		    ab02Data[i].data.aac001=response.data[i].aac001;		
	  		    ab02Data[i].data.aac003=response.data[i].aac003;	
	  		    ab02Data[i].data.aae180=response.data[i].aae180;
	  		    ab02Data[i].data.aab033=response.data[i].aab033;
	  		    ab02Data[i].data.aaz289=response.data[i].aaz289;
	  		    ab02Data[i].data.aaz157=response.data[i].aaz157;
	  		    ab02Data[i].data.aae030=response.data[i].aae030;
	  		    ab02Data[i].data.error=response.data[i].error;
		  	} 
	  		ab02Store.removeAll();
	  		ab02Store.add(ab02Data); 		
		}
		///////////////////////盘片导入后后台获取人员ID失败///////////////////////////
		function checkPersonBatchInsureFail(response){
			odin.showErrorMessage(response);
		}		
	    ///////////////////////选中标记////////////////////////////////////
	    var num=1;
		function changeBackMoney(){
	       num++;
		   if(num%2==0){
		      document.all.check.value=true;
		      return;
		   }else{
		   	  document.all.check.value=false;
		   }		
		}
		/////////////////////////修改险种后重新校验///////////////////////////
		function changeInsure(){
	        odin.getGridJsonData("ab02"); 
	        var ab02Data=document.all.ab02Data.value;
	        var aae140=document.all.aae140.value;
	        var aaz001=document.all.aaz001.value;
	        checkPersonBatchInsure(ab02Data,aae140,aaz001,checkPersonBatchInsureSuccess,checkPersonBatchInsureFail,true,true);				
		}		   

