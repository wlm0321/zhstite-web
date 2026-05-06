  var aaz001;
  function getInsureInfo(response){
    aaz001=response.data.aaz001;
	getInsureType(aaz001,getInsureInfoSuccess,getInsureTypeFail);
	getAae180ByAaz001(aaz001,getAae180ByAaz001Success,null,true,true);
	document.all.aae140.disabled=false;
	document.all.aaz001.value=aaz001;
	}
	//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getInsureInfo(rs);
	}
  function  getInsureInfoSuccess(response){ 
  	 document.all.aaz001.value=aaz001;
	 odin.reSetSelectData('aae140',response.data); 
	 odin.setSelectValue('aae140',response.data[0].key);
	 aae140=response.data[0].key;
	 odin.setSelectValue("eac066","10");//参保身份
	 document.all.aae180.value=1340;// 缴费基数
	 //odin.setSelectValue("aaz289","1002");
	 odin.setSelectValue("aab033","4");
     var aac033=SysParam.sysdate;
	 document.all.aac033.value=aac033.format('Y-m-d');
	 odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null);
	 var ab02Store=Ext.getCmp("ab02").store;
	 ab02Store.removeAll();
  }
  function getInsureTypeFail(response){
  	 odin.showErrorMessage(response);
  	 odin.reset();
  }
    
  function clear(){
	 	 odin.reset();	
	 }
  var aae140;
  function search(response){
	 aae140=document.all.aae140.value;
	 if(aae140==""){
	    odin.alert("未输入险种不无法查询");
	 }
	 //odin.setSelectValue("aaz289","1002");
	 getPersonInfo(aae140,aaz001,getPersonInfoSuccess,null);
	 }
	 
   function getPersonInfoSuccess(response){
	 var ab02Store=Ext.getCmp("ab02").store;
  	 var ab02Data=new Array(response.data.length);
  	 var aac033= document.all.aac033.value;
  	 var date=Date.parseDate(aac033,'Y-m-d');
  	 var date2=new Date();
  	 date2.format('Y-m');
  	 aae140=document.all.aae140.value;
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});	     
  			ab02Data[i].data.check=true;	
  			ab02Data[i].data.aae140=aae140;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  		    ab02Data[i].data.aae135=response.data[i].aae135;
  		    ab02Data[i].data.aac033=date;
  		    ab02Data[i].data.eac066=document.all.eac066.value;	
  		    ab02Data[i].data.aae180=document.all.aae180.value;
  		    ab02Data[i].data.aac001=response.data[i].aac001;		
  		    ab02Data[i].data.aaz289=document.all.aaz289.value;
  		    ab02Data[i].data.aab033=document.all.aab033.value;
  		    ab02Data[i].data.aac013="1";//用工形式1:原固定职工
  		    ab02Data[i].data.eaz036=date2;		//初定		
  		}       			
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);  		
	   
	 }
	//////////////////过滤征缴费率////////////////////
	function filterAaz289()
	{
	     var aae140=document.all.aae140.value;
	     var aaz289="";
		 odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null);
         odin.setSelectValue("aaz289",aaz289);
	     var ab02Store=Ext.getCmp("ab02").store;
  		 var ab02Data=new Array(ab02Store.data.length);
  		 for(var i=0;i<ab02Store.data.length;i++){
  		    ab02Data[i]=new Ext.data.Record({});
  		    ab02Data[i].data.check=ab02Store.data.itemAt(i).get('check');
  		    ab02Data[i].data.aae140=aae140;
  		    ab02Data[i].data.aac003=ab02Store.data.itemAt(i).get('aac003');
  		    ab02Data[i].data.aae135=ab02Store.data.itemAt(i).get('aae135');
  		    ab02Data[i].data.aac033=ab02Store.data.itemAt(i).get('aac033');
  		    ab02Data[i].data.eac066=ab02Store.data.itemAt(i).get('eac066');
  		    ab02Data[i].data.aab033=ab02Store.data.itemAt(i).get('aab033');
  		    ab02Data[i].data.aae180=ab02Store.data.itemAt(i).get('aae180');
  			ab02Data[i].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');
  			ab02Data[i].data.aac001=ab02Store.data.itemAt(i).get('aac001');
  		    ab02Data[i].data.aac013=ab02Store.data.itemAt(i).get('aac013');
  		    ab02Data[i].data.eaz036=ab02Store.data.itemAt(i).get('eaz036');
  		    ab02Data[i].data.error=ab02Store.data.itemAt(i).get('error');
  		 }  		
  		 ab02Store.removeAll();
  		 ab02Store.add(ab02Data);   
  		 odin.getGridJsonData("ab02"); 
         var ac01Data=document.all.ab02Data.value;
         checkPersonBatchInsure(ac01Data,aae140,document.all.payBaseFlag.value,checkPersonBatchInsureSuccess,null,true,true);    
         if(aae140=="21"){
         	document.all.aae180.value="0";
         }else{
         	getAae180ByAaz001(document.all.aaz001.value,getAae180ByAaz001Success,null,true,true);
         }    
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
        //alert(field);
        //var filter = "aaa105="+aae140+"";
	    if(field == 'aaz289'){
           odin.loadDataForSelectStore('aaz289_filter','AAZ289',aae140,null);
        }
	        
    } 
    ////////////////保存操作////////////////////////
  	function save()
  	{    
  	    document.all.aaz001.value=aaz001;
      	odin.getGridJsonData("ab02");  
      	odin.ext.getCmp('ab02').stopEditing(); 	  
      	odin.msg="批量增加中.....";
    	odin.submit(document.batchInsureAddForm,saveSuccess,null);
    } 
    function saveSuccess(response)
    {
  		odin.alert('保存成功',doOther); 		
    }
    function doOther(btn)
    {
         odin.reset();
    }
     ////////////////修改缴费基数//////////////////
    function changeAae180(){	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.aae180.value)){
	        alert("请输入数字(例如:100)");
	        document.all.aae180.value="";
	        return false;
	    }
	    odin.getGridJsonData("ab02");
	    var ab02Data=document.all.ab02Data.value;
	    var aae180=document.all.aae180.value;
	    getAae180ByPayBaseControl(ab02Data,aae180,getAae180ByPayBaseControlSuccess,null);		  
     }
   function getAae180ByPayBaseControlSuccess(response){
	    var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		for(var i=0;i<ab02Store.data.length;i++){
  		    ab02Data[i]=new Ext.data.Record({});
  		    ab02Data[i].data.check=ab02Store.data.itemAt(i).get('check');
  		    ab02Data[i].data.aae140=ab02Store.data.itemAt(i).get('aae140');
  		    ab02Data[i].data.aac003=ab02Store.data.itemAt(i).get('aac003');
  		    ab02Data[i].data.aae135=ab02Store.data.itemAt(i).get('aae135');
  		    ab02Data[i].data.aac033=ab02Store.data.itemAt(i).get('aac033');
  		    ab02Data[i].data.eac066=ab02Store.data.itemAt(i).get('eac066');
  		    ab02Data[i].data.aab033=ab02Store.data.itemAt(i).get('aab033');
  		    ab02Data[i].data.aae180=response.data[i].aae180;
  			ab02Data[i].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');
  			ab02Data[i].data.aac001=ab02Store.data.itemAt(i).get('aac001');
  		    ab02Data[i].data.aac013=ab02Store.data.itemAt(i).get('aac013');
  		    ab02Data[i].data.eaz036=ab02Store.data.itemAt(i).get('eaz036');
  		    ab02Data[i].data.error=ab02Store.data.itemAt(i).get('error');
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);  
     
   } 
 function changeAaz289(){
        var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		var aaz289=document.all.aaz289.value;
  		for(var i=0;i<ab02Store.data.length;i++){
  		    ab02Data[i]=new Ext.data.Record({});
  		    ab02Data[i].data.check=ab02Store.data.itemAt(i).get('check');
  		    ab02Data[i].data.aae140=ab02Store.data.itemAt(i).get('aae140');
  		    ab02Data[i].data.aac003=ab02Store.data.itemAt(i).get('aac003');
  		    ab02Data[i].data.aae135=ab02Store.data.itemAt(i).get('aae135');
  		    ab02Data[i].data.aac033=ab02Store.data.itemAt(i).get('aac033');
  		    ab02Data[i].data.eac066=ab02Store.data.itemAt(i).get('eac066');		    
  		    ab02Data[i].data.aaz289=aaz289;		    
  		    ab02Data[i].data.aab033=ab02Store.data.itemAt(i).get('aab033');
  			ab02Data[i].data.aae180=ab02Store.data.itemAt(i).get('aae180');
  			ab02Data[i].data.aac001=ab02Store.data.itemAt(i).get('aac001');
  		    ab02Data[i].data.aac013=ab02Store.data.itemAt(i).get('aac013');
  		    ab02Data[i].data.eaz036=ab02Store.data.itemAt(i).get('eaz036');
  		    ab02Data[i].data.error=ab02Store.data.itemAt(i).get('error');
  		}  	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);    
 }
    
    function changeAab033(){
     var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		for(var i=0;i<ab02Store.data.length;i++){
  		    ab02Data[i]=new Ext.data.Record({});
  		    ab02Data[i].data.check=ab02Store.data.itemAt(i).get('check');
  		    ab02Data[i].data.aae140=ab02Store.data.itemAt(i).get('aae140');
  		    ab02Data[i].data.aac003=ab02Store.data.itemAt(i).get('aac003');
  		    ab02Data[i].data.aae135=ab02Store.data.itemAt(i).get('aae135');
  		    ab02Data[i].data.aac033=ab02Store.data.itemAt(i).get('aac033');
  		    ab02Data[i].data.eac066=ab02Store.data.itemAt(i).get('eac066');		    
  		    ab02Data[i].data.aab033=document.all.aab033.value;		    
  		    ab02Data[i].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');
  			ab02Data[i].data.aae180=ab02Store.data.itemAt(i).get('aae180');
  			ab02Data[i].data.aac001=ab02Store.data.itemAt(i).get('aac001');
  		    ab02Data[i].data.aac013=ab02Store.data.itemAt(i).get('aac013');
  		    ab02Data[i].data.eaz036=ab02Store.data.itemAt(i).get('eaz036');
  		    ab02Data[i].data.error=ab02Store.data.itemAt(i).get('error');
  		}  	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 
    }
    function changeEac066(){
       var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		for(var i=0;i<ab02Store.data.length;i++){
  		    ab02Data[i]=new Ext.data.Record({});
  		    ab02Data[i].data.check=ab02Store.data.itemAt(i).get('check');
  		    ab02Data[i].data.aae140=ab02Store.data.itemAt(i).get('aae140');
  		    ab02Data[i].data.aac003=ab02Store.data.itemAt(i).get('aac003');
  		    ab02Data[i].data.aae135=ab02Store.data.itemAt(i).get('aae135');
  		    ab02Data[i].data.aac033=ab02Store.data.itemAt(i).get('aac033');
  		    ab02Data[i].data.aab033=ab02Store.data.itemAt(i).get('aab033');		    
  		    ab02Data[i].data.eac066=document.all.eac066.value;		    
  		    ab02Data[i].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');
  			ab02Data[i].data.aae180=ab02Store.data.itemAt(i).get('aae180');
  			ab02Data[i].data.aac001=ab02Store.data.itemAt(i).get('aac001');
  		    ab02Data[i].data.aac013=ab02Store.data.itemAt(i).get('aac013');
  		    ab02Data[i].data.eaz036=ab02Store.data.itemAt(i).get('eaz036');
  		    ab02Data[i].data.error=ab02Store.data.itemAt(i).get('error');
  		}  	
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 
    }
    
    function query(){search();}
    function compute(){}
    /////////////////修改本次参保日期//////////////////////////////
    function changeAac033(obj){
    	var opym=SysParam.opym;
    	var aac033=document.all.aac033.value;
    	if(controlDate(obj,aac033.length)==false){
    		document.all.aac033.value="";
    		return false;
    	}
        aac033=document.all.aac033.value;
  	    aac033=aac033.substr(0,4)+aac033.substr(5,2);
  	    if(parseInt(aac033)>parseInt(opym)){
	    	alert("参保日期不能大于业务期");
	    	document.all.aac033.value="";
	    	return false;
	    }      	
	}
	
	function excuteExcel(){
		var aaz001=document.all.aaz001.value;
		if(aaz001==""){
			alert("做人员险种批量增加时先查找单位信息");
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
        var ac01Data=document.all.ab02Data.value;
        var aae140=document.all.aae140.value;
        checkPersonBatchInsure(ac01Data,aae140,document.all.payBaseFlag.value,checkPersonBatchInsureSuccess,null,true,true);
        //getAac001FromExcuteExcel(ab02Data,getAac001FromExcuteExcelSuccess,getAac001FromExcuteExcelFail,true,true); 		
	}
	///////////////////////盘片导入后后台获取人员ID成功///////////////////////////
	function checkPersonBatchInsureSuccess(response){
		var aae140=document.all.aae140.value;
        var aac033= document.all.aac033.value;
  	    var date=Date.parseDate(aac033,'Y-m-d');
  	    var date2=new Date();
  	    date2.format('Y-m');
  	    var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
	  	for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});	     
  			ab02Data[i].data.check=response.data[i].check;	
  			ab02Data[i].data.aae140=aae140;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  		    ab02Data[i].data.aae135=response.data[i].aae135;
  		    ab02Data[i].data.aac033=date;
  		    ab02Data[i].data.eac066=document.all.eac066.value;	
  		    ab02Data[i].data.aae180=document.all.aae180.value;
  		    ab02Data[i].data.aac001=response.data[i].aac001;		
  		    ab02Data[i].data.aaz289=document.all.aaz289.value;
  		    ab02Data[i].data.aab033=document.all.aab033.value;
  		    ab02Data[i].data.aac013="1";//用工形式1:原固定职工
  		    ab02Data[i].data.eaz036=date2;		//初定		
  		    ab02Data[i].data.error=response.data[i].error;
	  	} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 		
	}
	///////////////////////盘片导入后后台获取人员ID失败///////////////////////////
	function getAac001FromExcuteExcelFail(response){
		odin.showErrorMessage(response);
	}
	
	///////////////////变动时间付初值////////////////////////////
	function insertAac033(){
	 	var aac033=SysParam.sysdate;
        //var time=date.substr(0,4)+"-"+date.substr(4,2)+"-01";
	 	document.all.aac033.value=aac033.format('Y-m-d');
	}
	
    ///////////////////////跟随养老/////////////////////////////
    function changeOldPayBase(){
        var oldpaybase=document.all.oldpaybase.checked;
        if(oldpaybase==true){
        	document.all.oldpaybase.checked=true;
        	document.all.medicalpaybase.checked=false;
        	document.all.payBaseFlag.value="old";
            odin.getGridJsonData("ab02"); 
            var ac01Data=document.all.ab02Data.value;
            checkPersonBatchInsure(ac01Data,aae140,document.all.payBaseFlag.value,checkPersonBatchInsureSuccess,null,true,true);
        }else{
        	if(document.all.medicalpaybase.checked==false){
        		document.all.payBaseFlag.value="0";
        	}
        }     	
    }
    
    ///////////////////////跟随医保/////////////////////////////
    function changeMedicalPayBase(){
        var medicalpaybase=document.all.medicalpaybase.checked;
        if(medicalpaybase==true){
        	document.all.oldpaybase.checked=false;
        	document.all.medicalpaybase.checked=true;
        	document.all.payBaseFlag.value="medical";
            odin.getGridJsonData("ab02"); 
            var ac01Data=document.all.ab02Data.value;
            checkPersonBatchInsure(ac01Data,aae140,document.all.payBaseFlag.value,checkPersonBatchInsureSuccess,null,true,true);        	
        }else{
        	if(document.all.oldpaybase.checked==false){
        		document.all.payBaseFlag.value="0";
        	}
        }        		
    }
    
    ////////////////////////获取缴费基数//////////////////////	   	
    function getAae180ByAaz001Success(response){
    	document.all.aae180.value=response.data;
    }

