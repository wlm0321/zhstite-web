
	var canSave = false;
	
	function input(){
		var aaz001 = document.all.aaz001.value;
		if(aaz001==null || aaz001==""){
			odin.alert("请先选择“单位”");
			return;
		}
    	document.getElementById("hide2").style.display="";    	
    	canSave = false;
	}
	
	function excuteExcel(){
		var gridData=readExcel("6");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
	           	listData[i-1].eac001=gridData[i][0];//社保编码
                listData[i-1].aac003=gridData[i][1];//姓名
	  			listData[i-1].aae135=gridData[i][2];//身份证
	  			listData[i-1].eic093=gridData[i][3];//退休时职务(岗位等级)
	  			listData[i-1].eic095=gridData[i][4];//月度补贴标准
	  			listData[i-1].eic100=gridData[i][5];//清算实补(2010-2011)		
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
  			if(response.data[i].flag=='1'){
  				rs[j] = new Ext.data.Record(response.data[i]);  				
  				rs[j].data.eae034=response.data[i].eae034s;
  				j++;
  			}else if(response.data[i].flag=='0'){
  				rs1[k] = new Ext.data.Record(response.data[i]);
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
		
		odin.getGridJsonData("list");
    	odin.submit(benefitGovBatchAdjustForm,doSuccess,null);			
    }
    
    function doSuccess(response){
  		odin.alert("保存成功",doOther);
    	canSave = false;
    }	
    
  	function  doOther(){
  		odin.reset();
  	}
    
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    	canSave = false;
    }
  
    function expExcelData1(){
		expExcel("list1");
	} 

	function doSelect(response){	
		document.all.aaz001.value = response.data.aaz001; 		        		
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
	
	
	
	
  

