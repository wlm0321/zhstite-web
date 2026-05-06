	var arrayStore = new Array(); 
	var canSave = false;
	var fileNameSim = "死亡人员导入查询";
	var sheetNameSim = "死亡人员导入查询";
	var querySQLSim = "";
	var eae003;
	var start_time;
	var end_time;
	function expPersonInfo(){		
		if(!canSave){
			odin.alert("请先查询，再导出数据!");
			return;
		}
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
		function doQuery(){
			eae003=document.all.eae003.value;
			start_time=document.all.start_time.value.substring(0,4) + document.all.start_time.value.substring(5,7) + document.all.start_time.value.substring(8,10);
			end_time=document.all.end_time.value.substring(0,4) + document.all.end_time.value.substring(5,7) + document.all.end_time.value.substring(8,10);		
			var sql="select a.aac001 aac001,a.eae003 eae003 ,a.eae007 eae007 ,a.aac003 aac003, " +
					"a.aae135 aae135,a.aic340 aic340, a.eic024 eic024,a.aac004 aac004,a.aac030 aac030 , " +
					"a.aac031 aac031,a.aac032 aac032 ,a.aae006 aae006 ,a.eac014 eac014,a.aae005 aae005 , " +
					"a.aic336 aic336 ,a.aic335 aic335 ,a.aic337 aic337, e.aab001 aab001 ,f.aab004 company,d.eac001 num ,  " +
					"d.aae135 idnum ,d.aac003 name1 ,d.aae005 tel , b.aae116 aae116,b.eab009 street ,b.aae006 address  " +
					"from ica8 a, ac60 b,ac01 d,ab01 e,ae10 f  " +
					"where   a.aac001=b.aac001 and b.aaz001=e.aaz001 and f.aaz001=b.aaz001 and b.aac001=d.aac001 ";
			
			
			if(!eae003==""){
				sql+=" and b.eae003 = "+ eae003;					
			}	
			if(!start_time==""){
				sql+=" and a.aic337 >=  to_date("+start_time+" ,'YYYYmmdd')";				
			}
			if(!end_time==""){
				sql+=" and a.aic337 <=  to_date("+end_time+" ,'YYYYmmdd')";					
			}
			var querySQL=sql;	
			querySQL += "  order by f.aaz001,d.eac001 ";	
			
			 var params = {};
			 
    		params.querySQL = querySQL;
    
    		params.sqlType = "SQL";
    	//	document.all.start_time.value=querySQL;
    		odin.loadPageGridWithQueryParams('list', params);

			querySQLSim ="select  e.aab001 单位编码 ,f.aab004 单位名称,d.aae135 社保身份证 ,d.eac001 手册编号 ,d.aac003 社保姓名 ,d.aae005 电话 ," +
					" b.aae116 发放状态, b.eab009 街道 ,b.aae006  地址 ,a.aac003 姓名,a.aac004 性别,a.aic335 死亡日期 " +
					",a.aae135 公民身份证,a.aac031 居委会,a.eac014 户主姓名,a.aac032 街路巷 ,a.aae006 门楼祥址 ,a.aae005 联系电话 ," +
					"a.aic340 受理时间,a.aac030 死亡年龄,a.aic337 导入时间" +
					"from ica8 a, ac60 b,ac01 d,ab01 e,ae10 f  " +
					"where   a.aac001=b.aac001 and b.aaz001=e.aaz001 and f.aaz001=b.aaz001 and b.aac001=d.aac001 ";
			
			if(!eae003==""){
				querySQLSim+=" and b.eae003 = "+ eae003;					
			}	
			if(!start_time==""){
				querySQLSim+=" and a.aic337 >=  to_date("+start_time+" ,'YYYYmmdd')";				
			}
			if(!end_time==""){
				querySQLSim+=" and a.aic337 <=  to_date("+end_time+" ,'YYYYmmdd')";					
			}
		
		
		
		
				querySQLSim += " order by f.aaz001,d.eac001";	
				canSave = true;
		}

 //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);

    }

