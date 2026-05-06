	var aaz001;
	var aaz159;
	var aac001;
	var aac013;
	var canSave = false;
	var aac003;
	var aae135;
	function doSelect(record){		
		aac001 = record.aac001;
		document.all.aac001.value=record.aac001;
				//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		
		
		aae135 = record.aae135;
		//人员姓名
		aac003 = record.aac003;
		
		loadBasicMessage(aac001,loadBasicMessageSucc,failfun);		
	}
	
	function loadBasicMessageSucc(response){
						//取历史发放信息
    	var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 from ac82 t where t.aac001="+aac001+" and t.eae003 in ('12','13','15') order by t.aae002 desc";
								
		var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('grid3', params);
    		
    	 odin.setSelectValue("enc010",response.data.enc010);	 
		 aaz159=response.data.aaz159;
		 aaz001=response.data.aaz001;
		 odin.setSelectValue("aac013",response.data.aac013);

 	 	 aac013=response.data.aac013;
 	 	 	 	
	 	if(response.data.cc<0){
		 	if(!confirm("该人员在系统中还有欠费，金额为"+response.data.cc+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
			 }
		 }
	 	
	 	if(confirm("是否打印关系申请表一式三联？")){
  				odin.billPrint("JX02010115",""," AAC001  "+aac001,false);
  				odin.billPrint("JX02010116",""," AAC001  "+aac001,false);
  			    odin.billPrint("JX02010117",""," AAC001  "+aac001,false);
  		}	 
  		
//  		
//  		if(response.data.flag1==0){			
//	  	if(!confirm("该人在本业务期已经有调资!  " +"\n" +" 继续操作点 “确定” ")){  		
//	      				odin.reset();
//	      				return;
//		 }	  			
//		}
//  		
//  		
  		
  		
  		
  		
  			 
		 canSave = true;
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
				odin.alert("付款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
//		var data=odin.getGridJsonData("griddata");
//	
//	
//	
	
		odin.submit(PayBack2Form,saveSuccess,failfun);
	
	}
	function saveSuccess(response){		
		var	aaz002 = response.data;		
  			   if(confirm("是否打印其他一次性收支结算单？")){  				
	  				odin.billPrint("JX02010112","","YWRZID "+aaz002,false);	
	  				odin.billPrint("JX02010113","","YWRZID "+aaz002,false);	
	  				//odin.billPrint("JX02010114","","YWRZID "+aaz002,false);	
	  				odin.billPrint("JX02010118","","YWRZID "+aaz002,false);				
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
 			
//			if(aac013=='2'){//城镇 aac013=2 eae060=1
//					var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+12+"&eae060="+1,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");	
//		
//			}else{//农村aac013=3  eae060=0
//					var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+12+"&eae060="+0,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");	
//		
//			}	 
// 
			var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+12,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");	 
 			if(rs){			
			odin.addGridRowData('griddata',{aaa037:rs.aaa037,aaa036:rs.aaa036,aae019:0,eac062:0,eac063:0,eae060:0});		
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
		if(document.all.enc010.value==null || document.all.enc010.value==''){
			odin.alert("无该人员身份性质！")
			return ;
		}
	var enc010=document.all.enc010.value;
	count(aac001,enc010,countSucc,failfun);

	}
	
	function countSucc(response){	
		document.all.eac046.value=response.data.eac046;
		document.all.eic005.value=response.data.eic005;
		document.all.eic006.value=response.data.eic006;
	
	}
	
	
	
    function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	 function doDbClick(grid,rowIndex,event){
    	var ds=grid.store.data;
		var eaz047=ds.itemAt(rowIndex).get("eaz047");
		var aac001=document.all.aac001.value;
		window.showModalDialog(contextPath+"/pages/suburbiamgmt/allaroundquery/HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
	}
    
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = aac003;
			document.all.aae136.value = aae135;
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
	
	
 

