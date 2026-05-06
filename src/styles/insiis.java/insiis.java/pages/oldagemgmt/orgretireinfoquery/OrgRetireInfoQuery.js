
	var canSave = false;

	var fileNameSim = "单位离退休人员名册";
	var sheetNameSim = "单位离退休人员名册";
	var querySQLSim = "";
	
	function doQuery(){
		
		var aaz001 = document.all.aaz001.value;
		var eae003 = document.all.eae003.value;
		
		if(aaz001 == null || aaz001 == ""){
			odin.alert("必须先选择单位！");
			return;
		}
		
		if(eae003 == null || eae003 == ""){
			odin.alert("必须先选择待遇类别！");
			return;
		}
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
    	querySQLSim = "select ac01.eac001 社保编码,ac01.aac003 姓名,ac01.aae135 证件号码," 
    		+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=ac01.aac004) 性别," 
			+"decode(ac01.aac006,0,'',decode(sign(ac01.aac006-20100101),1,'',to_char(to_date(ac01.aac006,'yyyyMMdd'),'yyyy-MM'))) 出生日期,"
			+"decode(nvl(ac01.aac007,''),'','',to_char(to_date(ac01.aac007,'yyyyMMdd'),'yyyy-MM-dd')) 参加工作日期,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AIC161' and aa10.aaa102=ic10.aic161) 退休类别," 
			+"to_char(ic10.aic162,'yyyy-MM') 退休年月,to_char(to_date(ac60.eae007,'yyyyMM'),'yyyy-MM') 享受开始年月,"
			+"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAE116' and aa10.aaa102=ac60.aae116) 发放状态,ac61.txgz 退休工资"
			+" from Ac01 ac01,Ac60 ac60,Ic10 ic10,"
			+"(select c.aac001,c.eae003,sum(a.aae019) txgz from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and c.eae003='"+eae003+"' and b.eae003=c.eae003 and c.eae003 in ('10','11','16','13') and c.aae116='0' and c.aaz001="+aaz001+" and "+temp_date+">=a.aae041 and ("+temp_date+"<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61"
			+" where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003 in ('10','11','16','13') and ac60.aae116='0'  and ac60.eae003=ic10.aae140 and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+)"
			+"and ac60.eae003='"+eae003+"' and ac60.aaz001="+aaz001+" order by ac01.eac001";
		
		loadBasicMessage(aaz001,eae003,loadSuccFun,loadFailFun);	
	}
	
	function loadSuccFun(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.length);
    	var  j=0;
    	var k=0;
  		for(i=0;i<response.data.length;i++){
  			
    		rs[i] = new Ext.data.Record(response.data[i]);
    		k=k+response.data[i].txgz;
    		j=j+1;
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
  		document.all.aaaaaa.value=j;
  		document.all.bbbbb.value=k.toFixed(2);
  		canSave= true;
	} 
	
	
	function loadFailFun(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
	
	function expPersonInfo(){
		if(!canSave){
			odin.alert("请先查询，再导出数据！");
			return;
		}

		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    	canSave= false;
	}	

	function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}
	

