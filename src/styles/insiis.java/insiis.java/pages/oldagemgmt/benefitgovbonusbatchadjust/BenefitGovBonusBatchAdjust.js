
	var canSave = false;
	var fileNameSim = "单位年终补贴发放信息查询";
	var sheetNameSim = "单位年终补贴发放信息查询";
	var querySQLSim = "";
	function input(){
		var aaz001 = document.all.aaz001.value;
		if(aaz001==null || aaz001==""){
			odin.alert("请先选择“单位”");
			return;
		}
    	document.getElementById("hide2").style.display="";    	
    	canSave = false;
	}
	
	function query(){
	  	var aaz001 = "0";
	  	doQuery(); 
		//loadPersonInfo(aaz001,loadPersonInfoSucc,null);
	}
	
  
    function loadPersonInfoSucc(response){
	 	var benefitListStore = Ext.getCmp("list").store;
    	var rs = new Array();
  		for(i=0;i<response.data.length;i++){
  			rs[i] = new Ext.data.Record(response.data[i]);
    	}
    	benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
	 	canSave = true;	
	 }
	 
	
	function save(){
    	if(!canSave){
			odin.alert("！");
			return;
		}
		
    	odin.submit(benefitGovBonusBatchForm,doSuccess,null);			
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
  

	function doSelect(response){	
		document.all.aaz001.value = response.data.aaz001; 		        		
	}  
	
function doQuery(){
	 var sql_hz = "select Null aac001, Null Aaz001, Null Eac001, Null Aac003, '汇总' Aae135,Null  Aic162, Null Eae007,Null Eic090, Null Eic091, Null Eic092,count(0) Nzbtbz,Null Nzbtyf,sum(Nzbtje) Nzbtje from (select Ceil((Case When b.Eic090 Is Not Null Then (Select Max(Eie005) From Iaa6 Where Aaa100 = 'EIC090' And Aaa102 = Nvl(b.Eic090, '') "+
      		"And Eaa021 = (Select Max(Eaa021) From Iaa6 Where Aaa100 = 'EIC090' And Aaa102 = Nvl(b.Eic090, '') And Eaa021 <= To_Char(Sysdate, 'yyyymm')))"+
      		"Else Case When b.Eic091 Is Not Null Then (Select Max(Eie005) From Iaa6  Where Aaa100 = 'EIC091'"+
      		"And Aaa102 = Nvl(b.Eic091, '') And Eaa021 = (Select Max(Eaa021) From Iaa6 Where Aaa100 = 'EIC091' And Aaa102 = Nvl(b.Eic091, '') And Eaa021 <= To_Char(Sysdate, 'yyyymm')))"+
      		"Else (Select Max(Eie005) From Iaa6 Where Aaa100 = 'EIC092' And Aaa102 = Nvl(b.Eic092, '')"+
      		"And Eaa021 = (Select Max(Eaa021) From Iaa6  Where Aaa100 = 'EIC092' And Aaa102 = Nvl(b.Eic092, '') And Eaa021 <= To_Char(Sysdate, 'yyyymm')))"+
      		"End End) * (Sbp_Public.f_Monbetween(To_Char(Sysdate, 'yyyy') || '12',  Greatest(a.Eae007, To_Char(Sysdate, 'yyyy') || '01')) + 1) / 12) Nzbtje"+
      		" From Ac60 a, Ic10 b, Ac61 c, Ac01 d Where a.Aac001 = b.Aac001  And b.Aae140 = '11' And a.Eae003 = '11'"+
      		" And a.Aac001 = c.Aac001 And c.Aaa036 = '111801' And a.Aae116 = '0' And a.Aac001 = d.Aac001 and c.aae042 is null)";
      		
		var sql = "select * from (Select a.Aac001, a.Aaz001, d.Eac001, d.Aac003,  d.Aae135,"+
			"To_Char(b.Aic162, 'yyyymmdd') Aic162, a.Eae007, b.Eic090, b.Eic091, b.Eic092,"+
			"Case When b.Eic090 Is Not Null Then (Select Max(Eie005) From Iaa6 Where Aaa100 = 'EIC090' And Aaa102 = Nvl(b.Eic090, '') "+
			"And Eaa021 = (Select Max(Eaa021) From Iaa6  Where Aaa100 = 'EIC090' And Aaa102 = Nvl(b.Eic090, '') And Eaa021 <= To_Char(Sysdate, 'yyyymm')))"+
			" Else Case When b.Eic091 Is Not Null Then (Select Max(Eie005)  From Iaa6  Where Aaa100 = 'EIC091' And Aaa102 = Nvl(b.Eic091, '') "+
			"And Eaa021 = (Select Max(Eaa021)  From Iaa6 Where Aaa100 = 'EIC091' And Aaa102 = Nvl(b.Eic091, '')  And Eaa021 <= To_Char(Sysdate, 'yyyymm')))"+
			"Else (Select Max(Eie005) From Iaa6 Where Aaa100 = 'EIC092' And Aaa102 = Nvl(b.Eic092, '') "+
			" And Eaa021 = (Select Max(Eaa021) From Iaa6 Where Aaa100 = 'EIC092'  And Aaa102 = Nvl(b.Eic092, '') And Eaa021 <= To_Char(Sysdate, 'yyyymm')))"+
			"End End Nzbtbz, Sbp_Public.f_Monbetween(To_Char(Sysdate, 'yyyy') || '12',  Greatest(a.Eae007, To_Char(Sysdate, 'yyyy') || '01')) + 1 Nzbtyf,"+
			"Ceil((Case When b.Eic090 Is Not Null Then (Select Max(Eie005) From Iaa6 Where Aaa100 = 'EIC090' And Aaa102 = Nvl(b.Eic090, '') "+
      		"And Eaa021 = (Select Max(Eaa021) From Iaa6 Where Aaa100 = 'EIC090' And Aaa102 = Nvl(b.Eic090, '') And Eaa021 <= To_Char(Sysdate, 'yyyymm')))"+
      		"Else Case When b.Eic091 Is Not Null Then (Select Max(Eie005) From Iaa6  Where Aaa100 = 'EIC091'"+
      		"And Aaa102 = Nvl(b.Eic091, '') And Eaa021 = (Select Max(Eaa021) From Iaa6 Where Aaa100 = 'EIC091' And Aaa102 = Nvl(b.Eic091, '') And Eaa021 <= To_Char(Sysdate, 'yyyymm')))"+
      		"Else (Select Max(Eie005) From Iaa6 Where Aaa100 = 'EIC092' And Aaa102 = Nvl(b.Eic092, '')"+
      		"And Eaa021 = (Select Max(Eaa021) From Iaa6  Where Aaa100 = 'EIC092' And Aaa102 = Nvl(b.Eic092, '') And Eaa021 <= To_Char(Sysdate, 'yyyymm')))"+
      		"End End) * (Sbp_Public.f_Monbetween(To_Char(Sysdate, 'yyyy') || '12',  Greatest(a.Eae007, To_Char(Sysdate, 'yyyy') || '01')) + 1) / 12) Nzbtje"+
      		" From Ac60 a, Ic10 b, Ac61 c, Ac01 d Where a.Aac001 = b.Aac001  And b.Aae140 = '11' And a.Eae003 = '11'"+
      		" And a.Aac001 = c.Aac001 And c.Aaa036 = '111801' And a.Aae116 = '0' And a.Aac001 = d.Aac001"+
      		" and c.aae042 is null order by b.eic090,b.eic091,b.eic092,a.eae007)";

	
       		

	    //odin.alert(sql_hz+" union all "+sql)
	    querySQLSim = "select Null 人员id, Null 单位id, Null 社保编码, Null 姓名, null 身份证,Null 退休时间, Null 待遇开始时间,Null 行政职务, Null 技术职称, Null 技术等级,null 年终补贴标准,Null 年终补贴发放月数,null 年终补贴发放金额 From dual Where 1=2  union all " + sql_hz +" union all "+sql;
    	var params = {};
    	params.querySQL = sql_hz+" union all "+sql;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
    	
    	
		
		canSave = true;	
	}
	
	
	function expPersonInfo(){
		
		if(!canSave){
			odin.alert("请先查询，再导出数据！");
			return;
		}
		//odin.alert(querySQLSim);
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
	

  

