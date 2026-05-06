	var aaz001;
	var aaz159;
	var aac001;
	var eae003;
	var canSave = false;
	function doSelect(record){		
		aac001 = record.aac001;
		document.all.aac001.value=record.aac001;
		loadBasicMessage(aac001,loadBasicMessageSucc,failfun);		
	}
	
	function loadBasicMessageSucc(response){
		 aaz159=response.data.aaz159;
		 aaz001=response.data.aaz001;
		 eae003=response.data.eae003;
		 document.all.aae140.value=response.data.eae003;;
		 canSave = true;
		 
		 aae145Change('21');
	}
	
	/**
	 * 根据领取人证件号获取银行账号信息
	 */
	function aae136change()
	{
		var aae136=document.all.aae136.value;
		getReciAcc(aae136,getReciAccSucc,null);
	}
	
	function getReciAccSucc(response)
	{
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.eaz049.value=response.data.eaz049;
		document.all.aae009.value=response.data.aae009;
	}
	function save(){
		
		if(document.all.aac001.value==null || document.all.aac001.value==''){
			odin.alert("请先查找人员信息！");
			return;
		}
		
		if(document.all.eac046.value==null || document.all.eac046.value==''){
			odin.alert("请先计算！");
			return;
		}
		document.all.aac001.value=aac001;
		document.all.aaz159.value=aaz159;
		document.all.aaz001.value=aaz001;
	
	
		var aae145 = document.all.aae145.value;
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			odin.alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "12"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				odin.alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		var data=odin.getGridJsonData("griddata");
	
	
	
	
		odin.submit(PayBack3Form,saveSuccess,failfun);
	
	}
	function saveSuccess(response){		
		var	aaz002 = response.data;		
  			   if(confirm("是否打印其他一次性收支结算单？")){  				
	  				odin.billPrint("JX02010120","","YWRZID "+aaz002,true);	
	  				odin.billPrint("JX02010121","","YWRZID "+aaz002,true);	
	  				odin.billPrint("JX02010122","","YWRZID "+aaz002,true);	
	  				odin.billPrint("JX02010141","","YWRZID "+aaz002,true);				
  			}
  			doOther();	
		}
	function doOther(){	
			odin.alert("保存成功");
   			clear();
		}
	function clear(){
  			odin.reset();
		}
	function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();
		return false;
	}	
   
     function doCount(){
     	
     }
     
		
	 function doReset(){
    	odin.reset();
    }
	
  function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display=""; 
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
			getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		
	}
	
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
	
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
			aae136change();
			
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
	
	function eae055Change(){
		
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
 	    function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    }  
	showResult2 = function(btn){
		if(btn=="ok"){     
			var grid=Ext.getCmp('griddata').store;
    		var records = odin.ext.getCmp('griddata').getSelectionModel().getSelections();
		} 
		
		    var count = records.length;
	    	for(var i=0;i<count;i++){
		    grid.remove(records[i]);
		
	    	}		
	}
			/////////////添加////////////
 function doAdd(){		  
 		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+eae003,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");	
		if(rs){
			odin.addGridRowData('griddata',{aaa037:rs.aaa037,aaa036:rs.aaa036,aae019:0,eac062:0,eac063:0});
		}    
    	canSave=false;
 }
 function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}
function doChange2(){
   				canSave=false; //编辑后，需计算才能保存
   }
   
 function doChange1(e){//设定个人账户金额不可编辑		
				var grid = e.grid;
			    var value = e.value;
			    var row = e.row;
			     var field = e.field;
			    var column = e.column;
			    var rowData = grid.store.getAt(row);
		
   }
 function compute(){
		
		if(document.all.aac001.value==null || document.all.aac001.value==''){
			odin.alert("请先查找人员！")
			return ;
		}	
	var aa=0;
	
		var grid =Ext.getCmp('griddata').store;
		for(var i=0;i<grid.data.length;i++){
			aa=aa+	parseFloat(grid.data.itemAt(i).get('aae019'));		
		}
		document.all.eac046.value=aa;	
	}
	
	
 

