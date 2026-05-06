	var canSave=false;
	var aac001;
	var year;
	var month;
	var aac006;
	function expExcelData(){
		expExcel("list");
	} 
	
	function expExcel(gridName){
	     getGridColumnHeader(gridName);
	     var charArray=["A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"];
		 var xls = new ActiveXObject ( "Excel.Application" );
		 xls.visible = true;
		 var newBook = xls.Workbooks.Add;
		 newBook.Worksheets.Add;
		 newBook.Worksheets(1).Activate;
		 for(var i=0;i<expArray.length;i++){
		     for(var j=0;j<expArray[0].length;j++){
		       if(expArray[i][j].length>13){
		          newBook.Worksheets(1).Columns(charArray[j]).columnwidth=expArray[i][j].length;  // 设置列宽度为18px
		       }else{
		          newBook.Worksheets(1).Columns(charArray[j]).columnwidth=13;  // 设置列宽度为13px
		       }  
		       newBook.Worksheets(1).Cells(i+1,j+1).value=expArray[i][j];  
		       newBook.Worksheets(1).Columns(charArray[j]).WrapText = true;
		       newBook.Worksheets(1).Columns(charArray[j]).NumberFormatLocal = "@";
		     }
	         
		 }
	}
	function doSelect(record){
		document.all.aac001.value = record.aac001;
		aac001=document.all.aac001.value;	
		basicVerify(aac001,basicVerifySucc,basicVerifyFail);	
		
		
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
			searchperson(aac001,SearchSucc,basicVerifyFail);		 			
	}
	
	function SearchSucc(response){
		
		odin.setSelectValue("enc010",response.data.enc010);
		odin.setSelectValue("aac013",response.data.aac013);
		if(!(response.data.aic162==null||response.data.aic162=="")){
			document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
		}
		document.all.aic162t.value = response.data.aic162t;
		var aic162=document.all.aic162.value;	
    	document.all.eae007.value = Date.addMonthYM(response.data.aic162t,1);
    	document.all.aae201.value = response.data.aae201/12;
    	document.all.aaz159.value = response.data.aaz159;
    	
    	document.all.aic165.value = response.data.aic165;
    	document.all.enc003.value = response.data.enc003;
    	document.all.enc005.value = response.data.enc005;
    	document.all.aic167.value = response.data.aic167;
    	odin.setSelectValue("enc001",response.data.enc001);
    	
    	
    	
    	
    	if(response.data.aaz001!=null){
    		document.all.aaz001.value = response.data.aaz001;
    		document.all.aab001.value = response.data.aab001;
			document.all.aab004.value = response.data.aab004;
    		document.all.aae010.value = response.data.aae010;
    		odin.setSelectValue("aae008",response.data.aae008);
    	}
  
    	
    	//取历史发放信息
    	var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 from ac82 t where t.aac001="+aac001+" and t.eae003 in ('10','12','13','15') order by t.aae002 desc";							
		var params = {};
    		params.querySQL = querySQL;
    		params.sqlType = "SQL";
    		odin.loadPageGridWithQueryParams('grid3', params);
    	
 	   	
    	   	search222person(aac001,Search222Succ,basicVerifyFail);
    	   	
	}
	
	function Search222Succ(response){
		
		
		
		    var benefitListStore1=Ext.getCmp("grid4").store;
    		var rss=new Array(response.data.length);
  			for(i=0;i<response.data.length;i++){
    			rss[i] = new Ext.data.Record(response.data[i]);
    		}
			benefitListStore1.removeAll();
  			benefitListStore1.add(rss);
  			
  			
	}
	
	
	 
	function basicVerifyFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	

	function compute(){
		
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		return;
    	}		
    	var eae007 = document.all.eae007.value;			
		if(eae007 == null || eae007 == ""){
    		odin.alert("“待遇享受开始年月”不能为空！");
    		return;
    	}

		var enc010 = document.all.enc010.value;		
		var aac013 = document.all.aac013.value;	
		if(aac013==null || aac013  == ""){
			odin.alert("“该人无户籍，请去征缴维护！");
    		return;
		}	
		var aae201 = document.all.aae201.value;	
				
    	countcal(aac001,eae007,aac013,enc010,aae201,calSucc,calFail);   
	}
	

    function calSucc(response){
  			var aa=0;
  			var benefitListStore=Ext.getCmp("list").store;
    		var rs=new Array(response.data.list.length);
  			for(i=0;i<response.data.list.length;i++){
    			rs[i] = new Ext.data.Record(response.data.list[i]);  				
    			aa=aa+parseFloat(response.data.list[i].eac063); 			
    		}  		
			benefitListStore.removeAll();
  			benefitListStore.add(rs);						
			document.all.eac063.value=aa.toFixed(2);	
			document.all.eic009.value = response.data.eic009	
			document.all.aac022.value = response.data.aac022;
			document.all.enc002.value = response.data.enc002;
			document.all.enc004.value = response.data.enc004;			
			document.all.eac062.value = response.data.eac062;
			canSave=true;

	}
	function calFail(response){	
   		odin.showErrorMessage(response);		
    }   


	function save(){		
		if(!canSave){
			odin.alert("请先点击[计算]按钮计算待遇");
		return;
		}
		
		var aae145 = document.all.aae145.value;
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			odin.alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(document.all.aac013.value==null || document.all.aac013.value == ""){
			odin.alert("该人户籍缺失，请选择后再保存！");
		}
		
		odin.getGridJsonData("list"); 
 		odin.submit(document.benfitconfirmresignagainForm,doSuccess,calFail);	
	}
	
	function doSuccess(response){
  		odin.alert("保存成功",doReset);
  	}
    
    function doReset(){
    	odin.reset();
    }
    
    
    function eic009change(){
		canSave=false;	
	}
	
	function aic162Change(obj){	
		var aic162t=document.all.aic162t.value;
    	if(aic162t.length != 6){
    		odin.alert("请输入正确格式的时间！例如：201001");
    		var aic162=document.all.aic162.value;
    		var temp = aic162.replace("-","");
    		document.all.aic162t.value = temp.substr(0,6);
    		return;
    	}
		document.all.aic162.value = new String(aic162t).substr(0,4)+"-"+new String(aic162t).substr(4,6)+"-01";		
		document.all.eae007.value = Date.addMonthYM(aic162t,1);
		canSave = false; 	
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
    
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
	}	

		

