	var canSave=false;
	var aac001;
	var year;
	var month;
	var aac006;
	
	function doSelect(record){
		document.all.aac001.value = record.aac001;
		document.all.aac006.value = record.aac006;
		aac001=document.all.aac001.value;
		aac006=document.all.aac006.value;
		 if(aac006<19491231){
		 	if(!confirm("该人出生年月早于19491231"+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
			 }
		 }
		var date = new Date();
		var nowdate=date.getFullYear()*10000+date.getMonth()*100 + 100+date.getDate();
		 if(aac006-0+600000>nowdate){
		 	alert("该人年龄没达到60周岁")
	      		odin.reset();
	      		return;
			 }
		var aic162=0;
		 if(aac006-0+600000<20181201){
		 	aic162=aac006-0+600000;
		 	document.all.aic162t.value=Math.floor(aic162/100);//odin.Ajax.formatDate(aic162); 
			document.all.aic162.value=aic162; 
			document.all.eae007.value = 201812;	
		 }else if(aac006-0+600000>20201231){
		 	alert("该人年龄不服合【2019】29号文件规定")
	      		odin.reset();
	      		return;
		 }else{
		 	aic162=aac006-0+600000;
		 	document.all.aic162t.value=Math.floor(aic162/100);//odin.Ajax.formatDate(aic162); 
			document.all.aic162.value=aic162; 
			document.all.eae007.value = Date.addMonthYM(document.all.aic162t.value,1);
		 }
				 		 		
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
			takeBindingBankCard(aac001,gettakeBindingBankCardSussess,null);
		 			
	}
	//获取绑定银行账号
	 function gettakeBindingBankCardSussess(record){
		//document.all.aae008.value=record.aae008;
		odin.setSelectValue('aae008',record.data.aae008);
		document.all.aae010.value=record.data.aae010;
		document.all.eaz049.value=record.data.eaz049;
		document.all.aae009.value=record.data.aae009;	   
}
	function SearchSucc(response){
		
		odin.setSelectValue("aab301",response.data.aab301);
		odin.setSelectValue("eab009",response.data.eab009);
		odin.setSelectValue("eab030",response.data.eab030);
		odin.setSelectValue("aac013",response.data.aac013);
		//alert(response.data.aic162);
	//	if(!(response.data.aic162==null||response.data.aic162=="")){
	//		document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
	//	}
		
	//	document.all.aic162t.value = response.data.aic162t;
	//	var aic162=document.all.aic162.value;	
    //	document.all.eae007.value = Date.addMonthYM(response.data.aic162t,1);
    	
    	if(response.data.aaz001!=null){
    		document.all.aaz001.value = response.data.aaz001;
    		document.all.aab001.value = response.data.aab001;
			document.all.aab004.value = response.data.aab004;
    		document.all.aae010.value = response.data.aae010;
    		odin.setSelectValue("aae008",response.data.aae008);
    	}
  
    	
    	//取历史发放信息
    	var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 from ac82 t where t.aac001="+aac001+" and t.eae003 in ('12','13','15') order by t.aae002 desc";
								
		var params = {};
    		params.querySQL = querySQL;
    		params.sqlType = "SQL";
    		odin.loadPageGridWithQueryParams('grid3', params);
    	
    	
	}
	
		
	
	
	 
	function basicVerifyFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	

	function doCount(){
		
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

		var enc001 = document.all.enc001.value;	
			
		if(enc001 == null || enc001 == ""){
    		odin.enc001("请先选择退休类型！");
    		return;
    	}
	
		var aic162t = document.all.aic162t.value;	
		if(aic162t == null || aic162t == ""){
    		odin.alert("“退休时间开始年月”不能为空！");
    		return;
    	}
	
		//普通高龄老人只享受60
		if(enc001!='01'){//正常		
			calCommon_1(aac001,eae007,aic162t,document.all.aac013.value,calCommonSucc,calculateFail);
			
		}
	
		//复退军人，必须先享受高龄老人的
		if(enc001=='01'){//复退
			
			if(document.all.aac022.value==null  || document.all.aac022.value=='' ){
				odin.alert("请先输入军龄！");
    			return;
			}
			
			var aac022 =document.all.aac022.value;
			calSoldier(aac001,eae007,aac022,aic162t,calSoldierSucc,calculateFail);
		}
		
    //	calculateBenefit(aac001,eic009,eae007,calculateSucc,calculateFail);   
	}
	
	function calCommonSucc (response){
		
			document.all.eac062.value = response.data.eac062;
    		//document.all.eac063.value = response.data.eac063;
    		document.all.eic009.value = response.data.eic009;
    		var aa=0;
    		var bb=0;
			var benefitListStore=Ext.getCmp("list").store;
    		var rs=new Array(response.data.list.length);
  			for(i=0;i<response.data.list.length;i++){
    			rs[i] = new Ext.data.Record(response.data.list[i]);
    			aa=aa+parseFloat(response.data.list[i].eac063);
    			bb=bb+parseFloat(response.data.list[i].aae019);
    		}
			benefitListStore.removeAll();
  			benefitListStore.add(rs);	
  			document.all.eac063.value=aa.toFixed(2);
  			document.all.eic009.value=bb.toFixed(2);					
			canSave=true;
	}

	
	function calculateFail(response){
		
   		odin.showErrorMessage(response);
		
    }   
    
    function calSoldierSucc (response){
    		var aa=0;
    		var bb=0;
    		document.all.eic009.value = response.data.eic009;
    		document.all.eac062.value = response.data.eac062;
    		//document.all.eac063.value = Math.floor(response.data.eac063*100)/100;
    		var benefitListStore=Ext.getCmp("list").store;
    		var rs=new Array(response.data.list.length);
  			for(i=0;i<response.data.list.length;i++){
    			rs[i] = new Ext.data.Record(response.data.list[i]);
    			aa=aa+parseFloat(response.data.list[i].eac063);
    			bb=bb+parseFloat(response.data.list[i].aae019);
    		}
			benefitListStore.removeAll();
  			benefitListStore.add(rs);	
			document.all.eac063.value=aa.toFixed(2);	
			document.all.eic009.value=bb.toFixed(2);	
			canSave=true;
    }
    

    function calculateSucc(response){
    	
   		document.all.eac062.value = response.data.eac062;
    	document.all.eac063.value = response.data.eac063;
    	
    	odin.setSelectValue("aae145","11"); //将支付方式默认设为"银行委托发放"
	   	if(document.all.eic009.value=="0" || document.all.eic009.value==0){
    		odin.alert("错误:“发放金额”不能为0!");
    		odin.reset();
    		return;
    	}
    	
    	canSave = true;	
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
 		odin.submit(document.DBTKOldBenfitconfirmForm,doSuccess,calculateFail);	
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
	function aac022Change(obj){	
		
		
		if(parseInt(new String(document.all.aac022_start.value))>parseInt(new String(document.all.aac022_end.value))){
				odin.alert("参军开始时间不能大于结束时间，请重先输入！");
    			return;
		}	
		if(document.all.aac022_start.value!=null && document.all.aac022_end.value!=null  &&  document.all.aac022_start.value!='' && document.all.aac022_end.value!=''        ){		
		var aac022_start =	parseInt(new String(document.all.aac022_start.value).substr(0,4))*12+parseInt((new String(document.all.aac022_start.value)).substr(4,2)*1);
	    var aac022_end =	parseInt(new String(document.all.aac022_end.value  ).substr(0,4))*12+parseInt((new String(document.all.aac022_end.value  )).substr(4,2)*1);		
		document.all.aac022.value= Math.ceil((aac022_end+1 -aac022_start)/12);			
		}
		
	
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

		

