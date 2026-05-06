	  
	var flag1 = false;
	var flag2 = false;
	
	var fileNameSim = "在职人员名单";
	var sheetNameSim = "在职人员名单";
	var querySQLSim = "";
	
	function doQuery(){
		var querySQL="select a.aaz001,a.eab001,b.aae044 from ab01 a,ae10 b,ab03 c where a.aaz001=b.aaz001 and a.aaz001=c.aaz001 and a.eab014='4'";
		//var querySQL="select a.aaz001,a.eab001,b.aae044 from ab01 a,ae10 b,ab03 c where a.aaz001=b.aaz001 and a.aaz001=c.aaz001 ";
		if(document.all.eab009n.value){
			querySQL=querySQL+" and c.aaz313='"+document.all.eab009n.value+"'";
		}
		if(document.all.eab001n.value){
			querySQL=querySQL+" and a.eab001 like '%"+document.all.eab001n.value+"%'";
		}
		
		querySQL += " order by a.eab001";
		
		var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('queryList', params);
	}
	
	function doClick(grid,rowIndex,e){
		var benefitListStore = Ext.getCmp("queryList").store;
		var aaz001 = benefitListStore.data.itemAt(rowIndex).get('aaz001');
		document.all.aaz001.value = aaz001;
		loadBasicMessage(aaz001,loadBasicSucc,loadBasicFail);
	}
	
	function loadBasicSucc(response){
		//单位编码
		document.all.eab001.value = response.data.eab001;
		//单位名称
		document.all.aae044.value = response.data.aae044;
		//单位类型
		odin.setSelectValue("aab019",response.data.aab019);
		//所属乡镇
		odin.setSelectValue("aaz313",response.data.aaz313);
		//联系人
		document.all.aae004.value = response.data.aae004;
		//联系电话
		document.all.aae005.value = response.data.aae005;
		//地址
		document.all.aae006.value = response.data.aae006;
		
		flag1 = true;
		flag2 = true;
		
	}
	
	function loadBasicFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
	
	function beforeTabChange(tabPanel,newTab,currentTab){    	
        if(newTab.getId()=="tab2"){//在职人员列表
        	if(flag1){
        		var aaz001 = document.all.aaz001.value;
        		if(aaz001 == null || aaz001 == ""){
    				return;
    			}
            	var querySQL="select a.aac001,a.eac001,a.aac003,a.aac004,a.aae135, " +
            			"floor(a.aac006/10000)||'-'||floor(mod(a.aac006,10000)/100)||'-'||mod(a.aac006,100) aac006, "+
            			"b.aac008,d.aae058," +
            			"to_char(d.eae046,'yyyy-MM-dd') eae046,a.aae006,a.aae013 "+
            			"from ac01 a,ac02 b,ac20 c,acn1 d " +
            			"where c.aaz001="+aaz001+" and c.aac001=b.aac001 and a.aac001=b.aac001 and d.aac001=a.aac001 and b.aae140='14' and c.aae140='14' and d.aae140='14' and b.eac070='0' and b.aac008='1' order by a.eac001"; 		
				
				querySQLSim = "select a.eac001 社保编码,a.aac003 姓名," +
						"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC004' and aa10.aaa102=a.aac004) 性别,"+ 
						"a.aae135 证件号码, " +
            			"floor(a.aac006/10000)||'-'||floor(mod(a.aac006,10000)/100)||'-'||mod(a.aac006,100) 出生日期, "+
            			"(select aa10.aaa103 from Aa10 aa10 where aa10.aaa100='AAC008' and aa10.aaa102=b.aac008) 参保状态,"+ 
            			"d.aae058 缴费金额," +
            			"to_char(d.eae046,'yyyy-MM-dd') 缴费时间,a.aae006 地址,a.aae013 备注 "+
            			"from ac01 a,ac02 b,ac20 c,acn1 d " +
            			"where c.aaz001="+aaz001+" and c.aac001=b.aac001 and a.aac001=b.aac001 and d.aac001=a.aac001 and b.aae140='14' and c.aae140='14' and d.aae140='14' and b.eac070='0' and b.aac008='1' order by a.eac001"; 		

				fileNameSim=document.all.aae044.value+"在职人员名单";
				sheetNameSim=document.all.aae044.value+"在职人员名单";
				
				var params = {};
    			params.querySQL = querySQL;
    			params.sqlType = "SQL";
    			odin.loadPageGridWithQueryParams('grid1', params);
    			flag1 = false;	
    		}	
        }
        if(newTab.getId()=="tab3"){//退休人员列表
        	if(flag2){
	        	var aaz001 = document.all.aaz001.value;
	           	if(aaz001 == null || aaz001 == ""){
    				return;
    			}
	           	var querySQL="select a.aac001,a.eac001 eac001s,a.aac003 aac003s,a.aac004 aac004s,a.aae135 aae135s, " +
            			"floor(a.aac006/10000)||'-'||floor(mod(a.aac006,10000)/100)||'-'||mod(a.aac006,100) aac006s, "+
            			"c.aic161 aic161s,b.eae007 eae007s,b.aae116 aae116s, " +
            			"to_char(c.aic162,'yyyy-MM-dd') aic162s, "+
            			"a.aae005 aae005s,a.aae007 aae007s,a.aae006 aae006s,c.aae013 aae013s "+
            			"from ac01 a,ac60 b,ic10 c " +
            			"where b.aaz001="+aaz001+" and c.aac001=b.aac001 and a.aac001=b.aac001 and b.eae003='14' and c.aae140='14' order by a.eac001"; 		
				
				var params = {};
    			params.querySQL = querySQL;
    			params.sqlType = "SQL";
    			odin.loadPageGridWithQueryParams('grid2', params);
    			flag2 = false;
	    	}	
        }
	}    
	
	function doDbClick1(grid,rowIndex,e){
		
		var benefitListStore=Ext.getCmp("grid1").store;
		var eac001 = benefitListStore.data.itemAt(rowIndex).get('eac001');
		
	    var tabs=top.main.tabs;
	    var aid="B5C0F796C901012C48B44A2EC9991B54";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){
	  		tabs.remove(tab);
	  	}
    	odin.loadPageInTab("B5C0F796C901012C48B44A2EC9991B54","/pages/ruralmgmt/allaroundquery/OpenAllAroundQueryAction.do?eac001="+eac001,false,"");
	}
	
	function doDbClick2(grid,rowIndex,e){
		
		var benefitListStore=Ext.getCmp("grid2").store;
		var eac001 = benefitListStore.data.itemAt(rowIndex).get('eac001');
		
	    var tabs=top.main.tabs;
	    var aid="B5C0F796C901012C48B44A2EC9991B54";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){
	  		tabs.remove(tab);
	  	}
    	odin.loadPageInTab("B5C0F796C901012C48B44A2EC9991B54","/pages/ruralmgmt/allaroundquery/OpenAllAroundQueryAction.do?eac001="+eac001,false,"");
	}
	
	function expPersonInfo(){
		var aaz001 = document.all.aaz001.value;
        if(aaz001 == null || aaz001 == ""){
    		return;
    	}
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
    
    

