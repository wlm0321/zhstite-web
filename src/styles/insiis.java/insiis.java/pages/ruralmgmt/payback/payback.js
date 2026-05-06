
	var canSave = false;
	function doSelect(record){		
		var aac001 = record.aac001;
		document.all.aac001.value=record.aac001;

		document.all.aae135.value=record.aae135;
		document.all.aac003.value=record.aac003;
		
		loadBasicMessage(aac001,loadBasicMessageSucc,failfun);		
	}
	
	function loadBasicMessageSucc(response){
		 document.all.aaz159.value=response.data.aaz159;
		 document.all.aaz001.value=response.data.aaz001;
		 odin.setSelectValue("aac013",response.data.aac013);

		document.all.aae145.value='21';
		aae145Change('21');//默认收支方式：社保直接发放
		 basicVerify(document.all.aac001.value,basicVerifySucc,failfun);
		 canSave = true;
	}
	
	function basicVerifySucc(response){
			if(response.data.length>0){
				for(var i=0;i<response.data.length;i++){	//显示待遇
	  				if(!confirm("该人享受:"+response.data[i].eae003+"待遇,发放状态为:"+response.data[i].aae116+",待遇开始时间为:"+response.data[i].eae007+ "\n" +"继续操作点 “确定”")){
	      				odin.reset();
	      				return;
					 }	
	  			}
			}
			
		//takeBindingBankCard(document.all.aac001.value,gettakeBindingBankCardSussess,null);
				 			
	}
	
	 //获取本人绑定银行账号
	 function gettakeBindingBankCardSussess(record){
		//document.all.aae008.value=record.aae008;
		odin.setSelectValue('aae008',record.data.aae008);
		document.all.aae010.value=record.data.aae010;
		document.all.eaz049.value=record.data.eaz049;
		document.all.aae009.value=record.data.aae009;	   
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
//		document.all.aac001.value=aac001;
//		document.all.aaz159.value=aaz159;
//		document.all.aaz001.value=aaz001;
//	
	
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
		odin.submit(payback_nbForm,saveSuccess,failfun);
	
	}
	function saveSuccess(response){		
		var	aaz002 = response.data;		
  			   if(confirm("是否打印其他一次性收支结算单？")){  				
	  				odin.billPrint("JX02010161","","YWRZID "+aaz002,true);	
	  				odin.billPrint("JX02010162","","YWRZID "+aaz002,true);	
	  				odin.billPrint("JX02010163","","YWRZID "+aaz002,true);	
	  				odin.billPrint("JX02010164","","YWRZID "+aaz002,true);				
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
	//
  function aae145Change(response){
		var aae145 = document.all.aae145.value;
		var eae021 = document.all.eae021.value;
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
			takeBindingBankCard(document.all.aac001.value,gettakeBindingBankCardSussess,null);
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
 		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+14,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");	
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
		document.all.eac046.value=Math.round(aa*100)/100;;	
	}
	
	
 

