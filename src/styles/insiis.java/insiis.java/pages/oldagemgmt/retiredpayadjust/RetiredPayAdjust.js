
	var canSave = false;
	function input(){
		var aaz001 = document.all.aaz001.value;
		if(aaz001==null || aaz001==""){
			odin.alert("请先选择“单位”");
			return;
		}
    	document.getElementById("daoru").style.display="";    	
    	canSave = false;
	}
	function excuteExcel(){
		var gridData=readExcel("7");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			if(gridData[i][0]==null||gridData[i][0]=='')
	  			{
	  				break;
	  			}
	  			else
	  			{
		  			listData[i]={}; 
		           	listData[i].eac001=gridData[i][0];//社保编码
	                listData[i].aac003=gridData[i][1];//姓名
		  			listData[i].aae135=gridData[i][2];//身份证
		  			listData[i].eic093=gridData[i][3];//退休时职务(岗位等级)
		  			if(gridData[i][4]==''||gridData[i][4]==null)
		  			{
		  				gridData[i][4]=0;
		  			}
		  			listData[i].zjltxf=gridData[i][4];//按职务增加离退休费
		  			if(gridData[i][5]==''||gridData[i][5]==null)
		  			{
		  				gridData[i][5]=0;
		  			}
		  			listData[i].zqzj=gridData[i][5];//34年10月1日之前出生再增加金额		
		  			if(gridData[i][6]==''||gridData[i][6]==null)
		  			{
		  				gridData[i][6]=0;
		  			}
		  			listData[i].zjzj=gridData[i][6];//34年10月1日至39年9月30日出生再增加金额
	  			}
	  		}  		
	  		var aaz001 = document.all.aaz001.value;	 
	  		var aae041 = document.all.aae041.value;	 
			var queryData = Ext.util.JSON.encode(listData);
			checkPersonInfoIsRight(aaz001,aae041,queryData,checkPersonInfoSucc,checkPersonInfoFail);
        }     
	}
	
	function checkPersonInfoFail(response){
		odin.showErrorMessage(response);
	}
  
    function checkPersonInfoSucc(response){
	 	var benefitListStore = Ext.getCmp("list").store;
	 	var benefitListStore1 = Ext.getCmp("list1").store;
    	var rs = new Array();
    	var rs1 = new Array();
    	var j=0;
    	var k=0;
  		for(i=0;i<response.data.length;i++){
  			if(response.data[i].errorMessage==null||response.data[i].errorMessage==''){
  				rs[j] = new Ext.data.Record(response.data[i]);  				
  				rs[j].data.eae034=response.data[i].eae034s;
  				j++;
  			}else{
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				rs1[k].data.errorMessage=response.data[i].errorMessage;
  				k++;
  			}
    	}
    	
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		benefitListStore1.removeAll();
  		benefitListStore1.add(rs1);	
	 	odin.alert("导入成功："+j+"条;错误："+k+"条");
	 	canSave = true;	
	 }
	 
	
	function save(){
    	if(!canSave){
			odin.alert("请先“导入调整人员”！");
			return;
		}
		
		//alert(canSave)
		odin.getGridJsonData("list");
    	odin.submit(RetiredPayAdjustForm_zt1,doSuccess,null);			
    }
    
    function doSuccess(response){
    	var savedate=new Date();
    	document.all.savedate.value=savedate;
  		odin.alert("保存成功",doOther);
    	canSave = false;
    }	
    
  	function  doOther(){
  		odin.reset();
  	}
    
    function expExcelData1(){
		expExcel("list1");
	} 

function aae041Change(){
		var aae041=document.all.aae041.value;
		if(aae041==null || aae041==""){
    		return;
    	}
		
    	if(aae041.length != 6){
    		odin.alert("请输入正确格式的时间！例如：201201");
    		document.all.aae041.value = "";
    		return;
    	}
	}
	function doSelect(response){	
		document.all.aaz001.value = response.data.aaz001; 	      		
	}  
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    	canSave = false;
    }
	
	
  

