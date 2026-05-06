	  
	var flag1 = true;
	var flag2 = true;
	var flag3 = true;
	var flag4 = true;
	var flag5 = true;
	var flag6 = true;
	var aac001;
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		 document.all.aac001.value = record.aac001;
	    aac001 = document.all.aac001.value;
		flag1 = true;
		flag2 = true;
		flag3 = true;
		flag4 = true;
		flag5 = true;
		
		loadRetireMessage(aac001,loadRetireMessageSucc,null);	
		//loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);	
	}
	
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function loadBasicMessageSucc(response){
		document.all.aab001.value=response.data.aab001;	
		document.all.aab004.value=response.data.aab004;
		document.all.aaz001.value=response.data.aaz001;
		
		
		document.all.eab001.value=response.data.eab001;//单位编码
		document.all.aae044.value=response.data.aae044;//单位名称
		document.all.aae036.value=response.data.aae036;//申报时间
		odin.setSelectValue("eac070",response.data.eac070);//享受待遇状态
		odin.setSelectValue("aac008",response.data.aac008);//人员参保状态
		odin.setSelectValue("aaz289",response.data.aaz289);//缴费档次
		document.all.aaa041.value=response.data.aaa041;//缴费总额
		document.all.aae005.value=response.data.aae005;//联系电话
		document.all.aae007.value=response.data.aae007;//邮政编码
		document.all.aae006.value=response.data.aae006;//地址
		document.all.aae013.value=response.data.aae013;//备注
		
		
		odin.setSelectValue("aab301",response.data.aab301);
		odin.setSelectValue("eab009",response.data.eab009);
		odin.setSelectValue("eab030",response.data.eab030);
		odin.setSelectValue("aac013",response.data.aac013);
        odin.setSelectValue("enc001",response.data.enc001);
	    odin.setSelectValue("enc010",response.data.enc010);

		
		
		
		var benefitListStore=Ext.getCmp("grid1").store;
    	var rs=new Array(response.data.grid1.length);
  		for(i=0;i<response.data.grid1.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid1[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
	}
	
    function doReset(){
    	odin.reset();
    }

   function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "1"){	//单位代发
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "0"){	//社保直接发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
		}
		if(aae145 == "2"){	//银行委托发放
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "3"){	//委托邮寄发放
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "4"){	//信汇
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display=""; 
		}
	}
	

    function beforeTabChange(tabPanel,newTab,currentTab){    	
//        if(newTab.getId()=="tab2"){//退休信息
//        	if(flag1){
//        		var aac001 = document.all.aac001.value;
//        		if(aac001 == null || aac001 == ""){
//    				return;
//    			}
//            	loadRetireMessage(aac001,loadRetireMessageSucc,null);	
//    		}	
//        }
        if(newTab.getId()=="tab2"){//支付信息
        	if(flag2){
	        	var aac001 = document.all.aac001.value;
	           	if(aac001 == null || aac001 == ""){
    				return;
    			}
/*    			
	           	var querySQL="select a.aae002,t.eac064,t.aaa036,b.aaa037,t.aae019 " +
						"from Ac82 a,Ac83 t,Aa17 b " +
						"where a.aac001="+aac001+" and a.eaz047=t.eaz047 and a.eae003='12' and t.aaa036=b.aaa036 " +
						"order by a.aae002,t.eac064,t.aaa036";		
*/
				var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 ,t.eic013,a.eaz999  from ac82 t,acda a  where t.aac001="+aac001+" and t.eae003 in ('12','13','15','14') and a.eaz047(+)=t.eaz047  order by t.aae002 desc";
								
				var params = {};
    			params.querySQL = querySQL;
    			params.sqlType = "SQL";
    			odin.loadPageGridWithQueryParams('grid3', params);
    			flag2 = false;
	    	}	
        }
        if(newTab.getId()=="tab3"){//账户信息
        	if(flag3){
	        	var aac001 = document.all.aac001.value;
	           	if(aac001 == null || aac001 == ""){
    				return;
    			}
	           	loadRetrieAccountInfo(aac001,loadRetrieAccountInfoSucc,null);
	    	}	
        }
        if(newTab.getId()=="tab4"){//账户信息
        	if(flag4){
	        	var aac001 = document.all.aac001.value;
	           	if(aac001 == null || aac001 == ""){
    				return;
    			}
	           	findbacksuccess(aac001,findback,null);
	    	}	
        }
         
        if(newTab.getId()=="tab5"){//变动记录
        	if(flag5){
	        	var aac001 = document.all.aac001.value;
	           	if(aac001 == null || aac001 == ""){
    				return;
    			}
				var querySQL="select t.aae002,(select A.AAA103 from AA10 A  where A.aaa100='EAC059' AND A.AAA102=t.eac059) eac059 ,(select A.AAA103 from AA10 A  where A.aaa100='EAC060' AND A.AAA102=t.eac060) eac060 ,t.eac061,t.aae013   from  ACD7 t where t.eae003 ='12' and  t.aac001="+aac001+"  order by t.aae002";						
				var params = {};
    			params.querySQL = querySQL;
    			params.sqlType = "SQL";
    			odin.loadPageGridWithQueryParams('grid9', params);
    			flag5 = false;
	    	}	
        } 
         
        if(newTab.getId()=="tab6"){//多重身份
        	if(flag6){ 
        		var aac001 = document.all.aac001.value;
	           	if(aac001 == null || aac001 == ""){
    				return;
    			}
        		search222person(aac001,Search222Succ,null);	
        }  
      
	} 
			
	}	
	   
	 function Search222Succ(response){
		
				    var benefitListStore1=Ext.getCmp("grid14").store;
		    		var rss=new Array(response.data.length);
		  			for(i=0;i<response.data.length;i++){
		    			rss[i] = new Ext.data.Record(response.data[i]);
		    		}
					benefitListStore1.removeAll();
		  			benefitListStore1.add(rss);
	 		}  
	 		
	 		
  function findback(response){
    	
    	document.all.aaa036.value=response.data.aaa036;//单位编码
    	document.all.aae019.value=response.data.aae019;//单位编码
    	
    	
    	var benefitListStore=Ext.getCmp("grid6").store;
    	var rs=new Array(response.data.grid6.length);
  		for(i=0;i<response.data.grid6.length;i++){
  			rs[i]=new Ext.data.Record({});
  			
  			if(response.data.grid6[i].aaz308=='0'){
  				rs[i].data.aaz308="月结算"
  			}else if (response.data.grid6[i].aaz308=='1'){
  				rs[i].data.aaz308="老系统结余"
  			}
    		rs[i].data.aae002=response.data.grid6[i].aae002;
    		rs[i].data.aae019=response.data.grid6[i].aae019;
    		rs[i].data.aae013=response.data.grid6[i].aae013;	
    		
    	} 	
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	flag4 = false;
  	
    }
  
    function loadRetireMessageSucc(response){
    	
    	document.all.aic162.value=response.data.aic162;//退休时间
		document.all.eae007.value=response.data.eae007;//待遇享受开始年月
		document.all.aic165.value=response.data.aic165;//个人账户总额
		document.all.eic009.value=response.data.eic009;//基本养老金
		odin.setSelectValue("aae116",response.data.aae116);//待遇发放状态
		odin.setSelectValue("aae145",response.data.aae145);//支付方式
		odin.setSelectValue("aae008",response.data.aae008);//银行行号
    	document.all.aae013s.value=response.data.aae013s;//备注
    	document.all.aae010.value=response.data.aae010;//银行帐号
//		document.all.eac014.value=response.data.eac014;//收款人姓名
//		document.all.eac015.value=response.data.eac015;//收款人地址
//		document.all.eac016.value=response.data.eac016;//收款人邮政编码
//    	document.all.eaz049.value=response.data.eaz049;//开户银行名称
//		document.all.aae009.value=response.data.aae009;//银行账户名称
//    	odin.setSelectValue("eae021",response.data.eae021);//领取人与参保人关系
//		document.all.aae133.value=response.data.aae133;//领取人姓名
//		document.all.aae136.value=response.data.aae136;//领取人证件号码
	
//		odin.setSelectValue("aab301",response.data.aab301);
//		odin.setSelectValue("eab009",response.data.eab009);
//		odin.setSelectValue("eab030",response.data.eab030);
		odin.setSelectValue("aac013",response.data.aac013);
		document.all.aab001.value=response.data.aab001;	
		document.all.aab004.value=response.data.aab004;
		document.all.aaz001.value=response.data.aaz001;
		document.all.aae006.value=response.data.aae006;
		document.all.counteac046.value=response.data.counteac046;//备注
		document.all.eic013s.value=response.data.eic013s;//备注
		if(response.data.aa==0){
		 	if(!confirm("该人员为正常享受遗属待遇"+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
			 }
		 }
	
	
	   odin.setSelectValue("enc001",response.data.enc001);
	   odin.setSelectValue("enc010",response.data.enc010);
	
		aae145Change();
		
//		var benefitListStore=Ext.getCmp("grid2").store;
//    	var rs=new Array(response.data.grid2.length);
//  		for(i=0;i<response.data.grid2.length;i++){
//    		rs[i] = new Ext.data.Record(response.data.grid2[i]);
//    	}
//		benefitListStore.removeAll();
//  		benefitListStore.add(rs);
	
	var temp = Date.addMonthYM(SysParam.pjym,1);
	
	var onData = new Array();
	var stopData = new Array();
	var bfData = new Array();
  	var griddataStore=Ext.getCmp("grid2").store;

	var j=0;
	var k=0;
	var m=0;

  	for(var i=0;i<response.data.grid2.length;i++){
  		if(response.data.grid2[i].flag=='0'){
  			if(response.data.grid2[i].aae042==null || response.data.grid2[i].aae042=="" ||response.data.grid2[i].aae042==0){
 				onData[k]=new Ext.data.Record({});
 				onData[k].data.aaa036=response.data.grid2[i].aaa036;
 				onData[k].data.aaa037=response.data.grid2[i].aaa037;
 				onData[k].data.eae005=response.data.grid2[i].eae005;
 				onData[k].data.aae041=response.data.grid2[i].aae041;
 				onData[k].data.aae019=response.data.grid2[i].aae019;
 				onData[k].data.aae013=response.data.grid2[i].aae013;
 				onData[k].data.aae042="";
 				onData[k].data.hz="在发";
 				k++;
 			}else{
 				var aae042=response.data.grid2[i].aae042;
 				if(parseInt(temp) > parseInt(aae042)){
 					stopData[j]=new Ext.data.Record({});
 					stopData[j].data.aaa036=response.data.grid2[i].aaa036;
 					stopData[j].data.aaa037=response.data.grid2[i].aaa037;
 					stopData[j].data.eae005=response.data.grid2[i].eae005;
 					stopData[j].data.aae041=response.data.grid2[i].aae041;
 					stopData[j].data.aae019=response.data.grid2[i].aae019;
 					stopData[j].data.aae042=response.data.grid2[i].aae042;
 					stopData[j].data.aae013=response.data.grid2[i].aae013;
 					stopData[j].data.hz="停发";
 					j++;
 				}else{
 					onData[k]=new Ext.data.Record({});
 					onData[k].data.aaa036=response.data.grid2[i].aaa036;
 					onData[k].data.aaa037=response.data.grid2[i].aaa037;
 					onData[k].data.eae005=response.data.grid2[i].eae005;
 					onData[k].data.aae041=response.data.grid2[i].aae041;
 					onData[k].data.aae019=response.data.grid2[i].aae019;
 					onData[k].data.aae042=response.data.grid2[i].aae042;
 					onData[k].data.aae013=response.data.grid2[i].aae013;
 					onData[k].data.hz="在发";
 					k++;
 				}
 			}				
  		}else{
  			bfData[m]=new Ext.data.Record({});
 			bfData[m].data.aaa036=response.data.grid2[i].aaa036;
 			bfData[m].data.aaa037=response.data.grid2[i].aaa037;
 			bfData[m].data.eae005=response.data.grid2[i].eae005;
 			bfData[m].data.aae041=response.data.grid2[i].aae041;
 			bfData[m].data.aae019=response.data.grid2[i].aae019;
 			bfData[m].data.aae042=response.data.grid2[i].aae042;
 			bfData[m].data.aae013=response.data.grid2[i].aae013;
 			bfData[m].data.hz="本月补发";
  			m++;
  		}
  	}

	griddataStore.removeAll();
  	griddataStore.add(onData);
  	griddataStore.add(stopData);
  	griddataStore.add(bfData);

	
	
	
	
	
    	flag1 = false;
    }
    
    function loadBenefitPayMessageSucc(response){
    	
    	var benefitListStore=Ext.getCmp("grid3").store;
    	var rs=new Array(response.data.grid3.length);
  		for(i=0;i<response.data.grid3.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid3[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	
    	flag2 = false;
    } 
    
    function loadRetrieAccountInfoSucc(response){
    	
    	var benefitListStore1 = Ext.getCmp("grid4").store;
    	var rs1 = new Array(response.data.grid4.length);
  		for(i=0;i<response.data.grid4.length;i++){
    		rs1[i] = new Ext.data.Record(response.data.grid4[i]);
    	}
		benefitListStore1.removeAll();
  		benefitListStore1.add(rs1);
    	
    	var benefitListStore=Ext.getCmp("grid5").store;
    	var rs=new Array(response.data.grid5.length);
  		for(i=0;i<response.data.grid5.length;i++){
    		rs[i] = new Ext.data.Record(response.data.grid5[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	
    	flag3 = false;
    	
    }	
    
     function doDbClick(grid,rowIndex,event){
    	var ds=grid.store.data;
		var eaz047=ds.itemAt(rowIndex).get("eaz047");
		var aac001=document.all.aac001.value;
		window.showModalDialog(contextPath+"/pages/suburbiamgmt/allaroundquery/HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
	}
	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	
    
    

