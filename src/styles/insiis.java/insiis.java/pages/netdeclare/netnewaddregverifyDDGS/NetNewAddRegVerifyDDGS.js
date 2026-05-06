	var aaz001;
	var cae001;
	function getDanWei(){
		var cae005_1=document.all.cae005_1.value;
		var cae005_2=document.all.cae005_1.value;
		var sql = "SELECT distinct c.aaz001,c.aab001,d.aab004,c.aab023"+
		 " FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,"+
		 "ae10 d WHERE a.cae001=b.cae001 AND b.cae002='43' AND b.cae006='2' and b.cae004='1' "+
		 "and a.aac050='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001 "
		 +" and 0=(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30')";
		 if(cae005_1){
		 	sql=sql+" and to_char(b.cae005,'yyyymmdd') >="+cae005_1.replace(/-/g,"");
		 }
		 if(cae005_2){
		 	sql=sql+" and to_char(b.cae005,'yyyymmdd') <="+cae005_2.replace(/-/g,"");
		 }
		
		var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
   	    //odin.alert(sql);
    	odin.loadPageGridWithQueryParams('grid2', params);
	}
	
	
	function getRenYuan(){
		var cae005_1=document.all.cae005_1.value;
		var cae005_2=document.all.cae005_1.value;
		var aaz001s_=document.all.aaz001s_.value;
		var sql = "SELECT a.aac014,a.aac011,a.aac015,a.aac257,a.aac001,c.aaz001,b.cae001,b.cae003,to_char(b.cae005,'yyyy-mm-dd') cae005,c.aab001,d.aab004,a.aab002,a.aac002,a.aac003,a.aac004,to_char(a.aac006,'yyyy-mm-dd') aac006,"+
		 " to_char(a.aac007,'yyyy-mm-dd') aac007,a.aac009,a.aac005,a.aae005,a.aae006,a.aac039,a.aac013,to_char(a.aae035,'yyyy-mm-dd') aae035,Sbp_Public.f_Get_Codeview('AAE160', a.aae160) aae160,decode(nvl(a.aae147,'2'),'2','0',a.aae147) aae147 "+
		 " FROM netrep_jxv6.net_ac21@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,"+
		 " ae10 d WHERE a.cae001=b.cae001 AND b.cae002='43' AND b.cae006='2' and b.cae004='1' "+
		 " and a.aac050='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001 "
		 +" and 0=(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30')";
		 if(cae005_1){
		 	sql=sql+" and to_char(b.cae005,'yyyymmdd') >="+cae005_1.replace(/-/g,"");
		 }
		 if(cae005_2){
		 	sql=sql+" and to_char(b.cae005,'yyyymmdd') <="+cae005_2.replace(/-/g,"");
		 }
		 if(aaz001s_){
		 	sql=sql+" and d.aaz001 in("+aaz001s_+")";
		 }
		var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
   	    //odin.alert(sql);
    	odin.loadPageGridWithQueryParams('grid1', params);
	}
	
	
	function ryxz(){
//    	document.getElementById("div1").style.display="none";
//		document.getElementById("div2").style.display="";
//		document.getElementById("div3").style.display="";		
		var gridItemStore=Ext.getCmp("grid2").store;
		var count=0;
		var tip="已选单位：";
		var aaz001s_="";
		var aaz001="";
		var rizhi="";
	    for(var i=0;i<gridItemStore.data.length;i++){
		 if(gridItemStore.data.itemAt(i).get('check')==true){
			var aa=gridItemStore.data.itemAt(i);
			//document.getElementById("lab1").innerHTML="已选待遇项目代码为："+aa.get("aaa036")+",待遇项目名称为："+aa.get("aaa037")+",调整值为:"+aa.get("eae030");
			if (count==0){ 
				tip=tip+aa.get("aab001")+":"+aa.get("aab004")
				aaz001s_=aa.get("aaz001");
				aaz001=aa.get("aaz001");
				rizhi="单位编码："+aa.get("aab001")+",单位名称："+aa.get("aab004");
			}else{
				tip=tip+","+aa.get("aab001")+":"+aa.get("aab004")
				aaz001s_=aaz001s_+","+aa.get("aaz001");				
			}
			count++;
		}
		}
		if(count==0){
			document.getElementById("lab1").innerHTML='tip:请选择待单位';
			alert('请选择待单位');
			return;
		}
		if(count>1){
			rizhi="共"+count+"家单位,";
			aaz001="";
		}
		document.all.aaz001.value=aaz001;
		document.all.rizhi.value=rizhi;
		document.all.aaz001s_.value=aaz001s_;
		document.getElementById("lab1").innerHTML=tip;
		document.getElementById("div1").style.display="none";
		document.getElementById("div2").style.top=document.getElementById("div3").offsetTop+document.getElementById("div3").offsetHeight;
		document.getElementById("div2").style.display="";
		document.getElementById("div3").style.display="";
		getRenYuan();
    }
    function xmxz(){    	
	var gridItemStore=Ext.getCmp("grid1").store;
	var count=0;
	var tip="";
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')==true){
			var aa=gridItemStore.data.itemAt(i);
			count++;
		}
		}
		if(count==0){
			document.getElementById("lab1").innerHTML='tip:请选择待遇人员';
		}else{
			document.getElementById("lab1").innerHTML='tip:已经选择'+count+"人";
		}
		document.getElementById("div1").style.top=document.getElementById("div3").offsetTop+document.getElementById("div3").offsetHeight;
		document.getElementById("div1").style.display="";
		document.getElementById("div2").style.display="none";
		document.getElementById("div3").style.display="";
    }
    
	function getInfo(){	
	    var cae005 = document.all.cae005.value;
	    if(cae005==null){
	    	cae005="";
	    }
	    if(aaz001==null){
	    	aaz001="";
	    }
	     getNewAddRegInfo(aaz001,cae005,getNewAddRegInfoSucc,null);
	     getOrganizationInfo(aaz001,cae005,getOrganizationInfoSucc,null);
	}
	
	function doDbClick(grid1,rowIndex,event){
		var obj ={};
		obj.cae001 = grid1.store.getAt(rowIndex).get("cae001");
		var rs=window.showModalDialog(contextPath+"/pages/netdeclare/netnewaddregverify/NetNewAddReg.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	}
	function onSave(){
		document.all.biaoji.value="1";
		Save();
	}
	function saveFail(){
		document.all.biaoji.value="2";
		Save();
	}
	function Save(){
		var gridItemStore=Ext.getCmp("grid1").store;
		var saveData=new Array();
		var j=0;
		var i=0;
		var rizhi=document.all.rizhi.value;	
		var aac001="";
		var biaoji=document.all.biaoji.value;	
		for(;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){	
				saveData[j]={};
				if(gridItemStore.data.itemAt(i).get('flag')==null||gridItemStore.data.itemAt(i).get('flag')==""){
	  	      		 alert("存在"+gridItemStore.data.itemAt(i).get('aac003')+":"+
	  	      		 gridItemStore.data.itemAt(i).get('aac002')+"未审查");
	  	      		 return;
	  	         }
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];				
				}				
				j++;
				if(j==1){
					if(gridItemStore.data.itemAt(i).get('aac001')){					
						aac001=gridItemStore.data.itemAt(i).get('aac001');
					}
					rizhi=rizhi+"身份证："+gridItemStore.data.itemAt(i).get('aac002')+
					"姓名："+gridItemStore.data.itemAt(i).get('aac003');
				}
				/*if(biaoji=="2"){
					if(!gridItemStore.data.itemAt(i).get('cae009')){
						alert("请填写审核不过原因");
					}
				}*/
			}}
			if(j>1){
		    	rizhi =rizhi+"共"+j+"人通过审核";	
		    	aac001="";
		    }
		    document.all.aac001.value=aac001;
		    document.all.rizhi.value=rizhi;
		    
		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
		document.all.grid1Data.value=store;
    	if(!store){
    		alert("请选择要审核的人");
    		return;
    	}
    	odin.submit(NetNewAddRegverifyDDGSForm,saveSuccess,null,null);
		/*document.all.falg.value="1";
		var mark=true;
		var store = odin.ext.getCmp('grid1').store;
		odin.getGridJsonData('grid1');
		var isCheck = false;
		for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       if(!rs.get('flag')==""||!rs.get('flag')==null){
	  	      		 mark=false;
	  	       }
	  	    }
		}
		if(mark){
      	      alert("请先审查！");
		}else{
	        odin.submit(NetNewAddRegverifyDDGSForm,saveSuccess,null,null); 			
		}
		*/
	}
	/*function saveFail(){
		document.all.falg.value="2";
		var store = odin.ext.getCmp('grid1').store;
		var isCheck = false;
		for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       if(rs.get('cae009')==""||rs.get('cae009')==null){
		  	       	alert("请在备注里输入审核不通过原因！");
		  	       	return;
		  	    }
	  	    }
	  	}
		odin.getGridJsonData('grid1');
        odin.submit(document.NetNewAddRegForm,fail,null); 
	}
	*/	
	function saveSuccess(){
		alert("审核成功！");
				odin.reset();
		//saveToNet(cae001,suss,null);
	}
	function fail(){
		alert("审核不通过！");
				odin.reset();
	}
	function clear(){
		odin.reset();
	}
	function suss(){
	}
	
	
	
	
	function getNewAddRegInfoSucc(response){
		var gridStore=odin.ext.getCmp("grid1").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=true;
  			grid1Data[i].data.cae001=(response.data[i])[0];
  			cae001=(response.data[i])[0];
  			grid1Data[i].data.cae003=(response.data[i])[1];
  			grid1Data[i].data.cae0005=(response.data[i])[2];
  			grid1Data[i].data.aab001 = (response.data[i])[3];
  			grid1Data[i].data.aab004 = (response.data[i])[4];
  			grid1Data[i].data.aab002=(response.data[i])[5];
  			grid1Data[i].data.aac002 = (response.data[i])[6];
  			grid1Data[i].data.aac003 = (response.data[i])[7];
  			grid1Data[i].data.aac004 = (response.data[i])[8];
  			grid1Data[i].data.aac006 = (response.data[i])[9];
  			grid1Data[i].data.cae009="";
  			grid1Data[i].data.aac007=(response.data[i])[10];
  			grid1Data[i].data.aac009=(response.data[i])[11];
  			grid1Data[i].data.aac005 = (response.data[i])[12];
  			grid1Data[i].data.aae005=(response.data[i])[13];
  			grid1Data[i].data.aae006 = (response.data[i])[14];
  			grid1Data[i].data.aac039 = (response.data[i])[15];
  			grid1Data[i].data.aac013=(response.data[i])[16];
  			grid1Data[i].data.aae035=(response.data[i])[17];
  			grid1Data[i].data.aae160=(response.data[i])[18];
  			
  			grid1Data[i].data.aaz001=(response.data[i])[19];
  			grid1Data[i].data.aae147=(response.data[i])[20];
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
     }
     
     function check(){
     	
	  	var gridItemStore=Ext.getCmp("grid1").store;
		var saveData=new Array();
		var j=0;		
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];					
				}
				j++;
			}}

		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
    	if(!store){
    		alert("请选择要核查的人员");
    		return;
    	}
    	getCheck(store,getCheckSuccess,null); 
    	//var store = odin.ext.getCmp('grid1').store;
	  	//var mark=false;
		/*for(var i=0;i<store.getCount();i++){
		  	rs=store.getAt(i);
		  	if(rs.get('check')==true){
				  mark=true;
		  	}
		}
		if(mark){
	        var gridJson = odin.getGridJsonData("grid1");
     		getCheck(gridJson,getCheckSuccess,null); 
 			
		}else{
			alert("先勾选再审查！！！");
		}
		*/

     }
     function getCheckSuccess(response){
     	var store=Ext.getCmp("grid1").store;
  		var data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			data[i]=new Ext.data.Record({}); 	
            data[i].data.check=response.data[i].check;
     		data[i].data.cae001=response.data[i].cae001;
     		if(response.data[i].error){
	  			data[i].data.error=response.data[i].error;
	  		}else{
	  			data[i].data.error="审查成功"
	  		}
	  		data[i].data.flag=response.data[i].flag;
	  		data[i].data.cae003=response.data[i].cae003;
  			data[i].data.cae005=response.data[i].cae005;
	  		data[i].data.aaz001=response.data[i].aaz001;
	  		data[i].data.aab002=response.data[i].aab002;
  			data[i].data.aab001=response.data[i].aab001;
  			data[i].data.aab004=response.data[i].aab004;
  			data[i].data.aac003=response.data[i].aac003;
  			data[i].data.aac002=response.data[i].aac002;
  			data[i].data.aac004=response.data[i].aac004;
  			data[i].data.aac006=response.data[i].aac006;
  			data[i].data.aac007=response.data[i].aac007;
  			data[i].data.aac009=response.data[i].aac009;
  			data[i].data.aac005=response.data[i].aac005;
  			data[i].data.aae005=response.data[i].aae005;
  			data[i].data.aae006=response.data[i].aae006;
  			data[i].data.aac039=response.data[i].aac039;
  			data[i].data.aac013=response.data[i].aac013;
  			data[i].data.aae035=response.data[i].aae035;
  			data[i].data.aae160=response.data[i].aae160;
  			data[i].data.cae009=response.data[i].cae009;
  			data[i].data.aae147=response.data[i].aae147;
  			data[i].data.aac011=response.data[i].aac011;
  			data[i].data.aac014=response.data[i].aac014;
  			data[i].data.aac015=response.data[i].aac015;
  			data[i].data.aac257=response.data[i].aac257;
  		}  		
  		
  		store.removeAll();
  		store.add(data); 	
  		alert("审查成功！");
     }
     
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInfo(rs);
	}
	function getOrgInfo(rs)
	{
		 aaz001=rs.data.aaz001;
		var aab030=rs.data.aab030;

	}
	
	function getOrganizationInfoSucc(response){
		var gridStore=odin.ext.getCmp("grid2").store;
        var grid2Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid2Data[i]=new Ext.data.Record({});
  			grid2Data[i].data.aaz001 = (response.data[i])[0];
  			grid2Data[i].data.aab001 = (response.data[i])[1];
  			grid2Data[i].data.aab004 = (response.data[i])[2];
  			grid2Data[i].data.aab023 = (response.data[i])[3];
  		
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid2Data);
  		aaz001=document.all.aaz001.value;
  		if(aaz001!=""&&aaz001!=null){
	   		document.all.aab001_.value=grid2Data[0].data.aab001;
	  		document.all.aab004_.value=grid2Data[0].data.aab004; 			
  		}

	}
	
     
     	

