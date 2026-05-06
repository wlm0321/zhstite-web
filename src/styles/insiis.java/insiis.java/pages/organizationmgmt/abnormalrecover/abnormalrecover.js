    //////////////////桌面清屏/////////////////
	 function clear(){
       	odin.reset();	
	 } 
	
   
   
         //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
     	var aae035 = document.all.aae035.value;	
     	     	if(aae035=='' || aae035==null ){
     			alert("请先填写日期！");
     			odin.reset();
     	}
     	
		var gridData=readExcel("2");
 		var ab01Store=Ext.getCmp("ab01").store;
  		var ab01Data=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ab01Data[i]=new Ext.data.Record({}); 
	            ab01Data[i].data.check=true;
	            ab01Data[i].data.num=gridData[i][0];//序号
	           	ab01Data[i].data.aab030=gridData[i][1];//税号
	  		}  		
	  		ab01Store.removeAll();
	  		ab01Store.add(ab01Data); 
        }
        var ab01Json = odin.getGridJsonData("ab01"); 
        checkUnitInsure(ab01Json,checkUnitInsureSuccess,null);  
	 }
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkUnitInsureSuccess(response){
	 	var ab01Store=Ext.getCmp("ab01").store;
  		var ab01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab01Data[i] = new Ext.data.Record(response.data[i]);
 			ab01Data[i].data.num=ab01Store.data.itemAt(i).get('num');//序号
  			ab01Data[i].data.aab001=response.data[i].aab001;
  			ab01Data[i].data.aab004=response.data[i].aab004;
  			ab01Data[i].data.aab030=response.data[i].aab030;
  			ab01Data[i].data.aae140="";
  			ab01Data[i].data.aae160="地税非正常户数据";
  			ab01Data[i].data.error=response.data[i].error;

  		}  		
  		ab01Store.removeAll();
  		ab01Store.add(ab01Data); 	 	
	 }
	 
	 
	 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
	 	//odin.reset();
	 }
	 
	 
	  function save(){
     	odin.getGridJsonData("ab01");
     	odin.submit(document.UnitInsureRecoverForm,saveSuccess,failfun);
     }
     
     ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');	
		odin.reset();	
	}
	
   
   function query(){
   	 var obj={};
   	 	obj.aae035=document.all.aae035.value;
   	 	obj.aab001=document.all.aab001.value;
   	 getAbnormalInfo(obj,getAbnormalInfoSucc,null);
   }
   function getAbnormalInfoSucc(response){
	   	var ab01Store=Ext.getCmp("ab01").store;
		var ab01Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			ab01Data[i] = new Ext.data.Record(response.data[i]);
			ab01Data[i].data.aab001=response.data[i].aab001;
			ab01Data[i].data.aaz001=response.data[i].aaz001;
			ab01Data[i].data.aab004=response.data[i].aab004;
			ab01Data[i].data.aab030=response.data[i].aab030;
			ab01Data[i].data.aae160=response.data[i].aae160;
			ab01Data[i].data.aae035=response.data[i].aae035;
			ab01Data[i].data.aae036=response.data[i].aae036;
			ab01Data[i].data.aae161=response.data[i].aae161;
		}  		
		ab01Store.removeAll();
		ab01Store.add(ab01Data); 	 
   }
	function compute(){}
//退休失败导出
	function expExcelData2(){
		expExcel("ac01");	
	}
	var aaz001;
	var aab001
	function getOrgInfo(response){
		 if(response.data.aaz001!=aaz001){
		  	aab001=response.data.aab001;
		 } 
	}
	//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInfo(rs);
	}
	
	function query1(){
		var obj={};
		var aae012 = document.all.aae012.value;
		if(aab001==""||aab001==null){
			aab001 = '0';
		}
		
		obj.aab001=aab001;
		obj.aae012=document.all.aae012.value;
		obj.aae015=document.all.aae015.value;
		getAbnormalInsure(obj,getAbnormalInsureSucc,null);
	}
	
	function getAbnormalInsureSucc(response){
		var ab01Store=Ext.getCmp("ab01").store;
		var ab01Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++){
			ab01Data[i] = new Ext.data.Record(response.data[i]);
			ab01Data[i].data.aab001=response.data[i].aab001;
			ab01Data[i].data.aaz001=response.data[i].aaz001;
			ab01Data[i].data.aab004=response.data[i].aab004;
			ab01Data[i].data.aae160=response.data[i].aae160;
			ab01Data[i].data.aae035=response.data[i].aae035;
			ab01Data[i].data.aae036=response.data[i].aae036;
			ab01Data[i].data.aae161=response.data[i].aae161;
			ab01Data[i].data.aae011=response.data[i].aae011;
			ab01Data[i].data.aae012=response.data[i].aae012;
			ab01Data[i].data.aae014=response.data[i].aae014;
			ab01Data[i].data.aae015=response.data[i].aae015;
		}  		
		ab01Store.removeAll();
		ab01Store.add(ab01Data); 
	}
	function checkrow(e){
        var store = e.grid.store;
        var data = store.data;
        var record = e.record;
        var field = e.field;//变更列列名
        var originalValue = e.originalValue;//变更前的值
        var value = e.value;//变更后的值
        row = e.row;
        var column = e.column;//第几列
        var rowData = store.getAt(row);
        var aae035=rowData.get("aae035");
        if(field=='aae036'){
        	if(value!=''){
	        	if(value.length!=8){
	        		alert("请输入8位数字的有效恢复日期");
	        		data.itemAt(row).set('aae036',"");
	        		data.itemAt(row).set('check',false);
	        		return false;
	        	}
	        	else if(value<aae035){
	        		alert("恢复日期不能小于暂停日期");
	        		data.itemAt(row).set('aae036',"");
	        		data.itemAt(row).set('check',false);
	        		return false;
	        	}
	        	else{
	        		data.itemAt(row).set('check',true);
	        	}
        	}
        	else{
	        	data.itemAt(row).set('check',false);
        	}
        }
	}
	
	function expExcelData1(){
	
		expExcel("ab01");
	} 
	
	
	
	
	
     

