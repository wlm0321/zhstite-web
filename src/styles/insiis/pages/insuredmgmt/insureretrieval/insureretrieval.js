var aac001;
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
	}
	
	function gridEdit(value, params, record, rowIndex, colIndex, ds){
		if(value == null || value == ""){
			
			return "<div style='background-color: rgb(180, 200, 220);'>请编辑</div>";
		}else{
			//return "<div style='background-color: rgb(0, 0, 0);'>"+value+"</div>";    			
			return value;
		}
	}	   
	
	//获取个人信息
	function findPersonInfo(response){
    	 aac001 = response.aac001;
    	 document.all.aac001_1.value=aac001;
    	 document.all.eac001_1.value=response.eac001;
    	 document.all.aac003.value=response.aac003;
    	 document.all.aae135_1.value=response.aae135;
    	 checkInsure(aac001,checkInsureSuccess,null);
	}
	
	function checkInsureSuccess(response){
		if(!response.data){
			odin.confirm("该人员养老已经存在不存在恢复",check10);
		}else{
			 getPersonnelShuXing(aac001,checkPersonInfoSuccess,null);
		}
	}
	
	function checkPersonInfoSuccess(response){
		var aac004=response.data.aac004;
  		var aac006=response.data.aac006;
  		var data=SysParam.sysdate.format('Ymd');
  		var birth=parseFloat(aac006.toString().substring(0,4))*12*30+parseFloat(aac006.toString().substring(4,6))*30+parseFloat(aac006.toString().substring(6,8));
  		var today=parseFloat(data.toString().substring(0,4))*12*30+parseFloat(data.toString().substring(4,6))*30+parseFloat(data.toString().substring(6,8));
  		var nl=parseInt(parseInt(today)-parseInt(birth));
  		if(aac004=="1"){
  			if(parseInt(nl)<21600){
  				odin.confirm("该人员没到退休年龄",check10);
  			}else{
  				checkAac001(aac001,checkAac001Success,null);
  			}
  		}else if(aac004=="2"){
  			if(parseInt(nl)<18000){
  				odin.confirm("该人员没到了退休年龄",check10);
  			}else{
  				checkAac001(aac001,checkAac001Success,null);
  			}
  		}
	}
	
	
	
	function checkAac001Success(response){
		if(!response.data){
			odin.confirm("城乡居保险种要求先退保,清空！",check10);
		}
	}
	
	
	function check10(btn){
		if(btn=="ok"){
			clear();
		}else{
			clear();
		}
	}
	
	
	   ///////////////////////添加缴费工资档案////////////
    function doAdd(){
		odin.addGridRowData('accountin',{aab001:'',aae041:'',aae042:'',aae180:''});  
				    
    }
    
    
     /////////////////////减少一行工资档案////////////////////////////////////////
    function doCancel(){
    	var grid=Ext.getCmp('accountin').store;
		var records = grid.data.length;
		var count = records;
		if(count>=1){
			if(grid.data.itemAt(count-1).get('aab001')!=""||grid.data.itemAt(count-1).get('aae041')!=""||
			grid.data.itemAt(count-1).get('aae042')!=""||grid.data.itemAt(count-1).get('aae180')!=""){
				odin.confirm('是否删除最后一行？',showResult2,'提示');
			}else{
				showResult2("ok");
			}
		}
    }  
    
	showResult2 = function(btn){
		if(btn=="ok"){     
	    	var grid=Ext.getCmp('accountin').store;
			var records = grid.data.length;
			var count = records;
			grid.remove(grid.data.itemAt(count-1));	
		}         
	}
	
	
	
	//保存补缴申请
	function save(){
		odin.ext.getCmp('accountin').stopEditing(); 
						 odin.getGridJsonData("accountin");  
		odin.submit(insureretrieval_whForm, saveSuccess, null);
	}
		
	//保存成功
	function saveSuccess(rm){
    	sno=rm.data;
		//alert(sno);
    	odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
	}
	
	function doOtherSucc(btn)
	{
		
		if(btn=="ok"){
//    		    odin.billPrint("JX01019001","","sno "+sno,true);//业务
////				odin.billPrint("JX01019002","","sno "+sno,true);//财务
//				odin.billPrint("JX01019003","","sno "+sno,true);//个人
//				odin.billPrint("JX01019024","","sno "+sno,true);//财政
				
				odin.billPrint("JX01019091","","sno "+sno,true);//业务
//				odin.billPrint("JX01019092","","sno "+sno,true);//财务
				odin.billPrint("JX01019093","","sno "+sno,true);//个人
				odin.billPrint("JX01019094","","sno "+sno,true);//财政
		}
   	
		odin.reset();
	}
	

