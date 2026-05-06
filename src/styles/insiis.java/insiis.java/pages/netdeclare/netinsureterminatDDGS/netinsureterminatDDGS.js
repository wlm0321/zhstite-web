	var aaz001;
	var cae005;
	var aae135;
	var aac001;
	var cae001;
	function getDanWei(){
		var cae005_1=document.all.cae005_1.value;
		var cae005_2=document.all.cae005_1.value;
		var sql = "SELECT distinct a.aab001 aaz001,d.aab001,e.aab004,d.aab023 from netrep_jxv6.net_ac23@SB_NET_LINK a, "+
		 " netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 AND a.aac001=c.aac001 "+
		 " and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002 ='45' and b.cae006='2' and b.cae004='1' "+
		 //" and 0=(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30')";
		 " and exists( select 1 from ac20 where aac001=c.aac001 and aaz001=e.aaz001 and aae140='30' and eac066='130' and aac031='1')";
		 if(cae005_1){
		 	sql=sql+" and to_char(b.cae005,'yyyymmdd') >="+cae005_1.replace(/-/g,"");
		 }
		 if(cae005_2){
		 	sql=sql+" and to_char(b.cae005,'yyyymmdd') <="+cae005_2.replace(/-/g,"");
		 }
		
		var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
   	    odin.alert(sql);
    	odin.loadPageGridWithQueryParams('grid2', params);
	}
	
	
	function getRenYuan(){
		var cae005_1=document.all.cae005_1.value;
		var cae005_2=document.all.cae005_1.value;
		var aaz001s_=document.all.aaz001s_.value;
		var sql = "SELECT  a.cae001,to_char(b.cae005,'yyyy-mm-dd') cae005,c.eac001,c.aac001,d.aab001,e.aab004,c.aac003, "+
		 " c.aae135,to_char(a.aae035,'yyyy-mm-dd') aae035,Sbp_Public.f_Get_Codeview('AAE160', a.aae160) aae160,a.aab001 aaz001 "+
		 " from netrep_jxv6.net_ac23@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ac01 c,ab01 d,ae10 e WHERE a.cae001=b.cae001 "+
		 " AND a.aac001=c.aac001 and d.aaz001=a.aab001 and e.aaz001=d.aaz001 and b.cae002='45' and b.cae006='2' and b.cae004='1' "+
		 " ";
		 //+" and 0=(select count(1) FROM netrep_jxv6.net_ac22@SB_NET_LINK  WHERE cae001=a.cae001 and aae140<>'30')";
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
	function findPersonInfo(response){
	  aac001=response.aac001;
//	  document.all.aac001.value = aac001;
//	  
//	  var eac001=response.eac001;
//	 var aac003=response.aac003;
//	 var aae135=response.aae135;
//	   document.all.eac001.value = eac001;
//	    document.all.aac003.value = aac003;
//	     document.all.aae135.value = aae135;
      if(aac001!=""&&aac001!=null){
      	var aaz001="";
      	var cae005="";
      	getPerInsuerTerminatInfo(aac001,aaz001,cae005,getPerInsuerTerminatInfoSucc,null);
      }
     
	}
	//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInfo(rs);
	}
	function getOrgInfo(rs)
	{
		 aaz001=rs.data.aaz001;
		var aab030=rs.data.aab030;

	}
	function getInfo(){	
	    var cae005 = document.all.cae005.value;
	    if(aac001==null){
	    	aac001="";
	    }
	    if(cae005==null){
	    	cae005="";
	    }
	    if(aaz001==null){
	    	aaz001="";
	    }
	    getPerInsuerTerminatInfo(aac001,aaz001,cae005,getPerInsuerTerminatInfoSucc,null);
      	 getOrganizationInfo(aaz001,cae005,getOrganizationInfoSucc,null);
	}
	function onSave(){
		document.all.biaoji.value="1";
		save();
	}
	function saveFail(){
		document.all.biaoji.value="2";
		save();
	}
	function save(){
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
					rizhi=rizhi+"身份证："+gridItemStore.data.itemAt(i).get('aae135')+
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
		//document.all.grid1Data.value=store;
		//document.all.saveData.value=store;
		//alert(document.all.saveData.value);
		//alert(document.all.grid1Data.value);
		document.all.aaa.value=store;
    	if(!store){
    		alert("请选择要审核的人");
    		return;
    	}
    	odin.submit(NetInsureTerminatDDGSForm,saveSuccess,null,null);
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
			odin.submit(document.NetInsureTerminatForm,saveSuccess,null); 
			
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
        odin.submit(document.NetInsureTerminatForm,fail,null); 
	}
	*/
	function saveSuccess(){
		alert("审核成功！");
		//saveToNet(cae001,suss,null);
		odin.reset();
	}
	function fail(){
		alert("审核不通过！");
		odin.reset();
	}
	function suss(){
	}
	function clear(){
		odin.reset();
	}
	
	
//	var aac001_1;
	function getPerInsuerTerminatInfoSucc(response){
		var gridStore=odin.ext.getCmp("grid1").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
//  			if(aac001_1==(response.data[i])[3]){
//  				grid1Data[i].data.check=false;
//  				grid1Data[i].data.error = "人员重复！";
//  			}else{
//  				grid1Data[i].data.check=true;
//  			}
			grid1Data[i].data.check=false;
  			grid1Data[i].data.cae001=(response.data[i])[0];
  			cae001 = (response.data[i])[0];
  			grid1Data[i].data.cae0005=(response.data[i])[1];
  			grid1Data[i].data.eac001 = (response.data[i])[2];
//  			aac001_1 = (response.data[i])[3];
  			grid1Data[i].data.aac001 = (response.data[i])[3];
  			grid1Data[i].data.aab001 = (response.data[i])[4];
  			grid1Data[i].data.aab004 = (response.data[i])[5];
  			grid1Data[i].data.aac003 = (response.data[i])[6];
  			grid1Data[i].data.aae135=(response.data[i])[7];
  			grid1Data[i].data.aae035 = (response.data[i])[8];
  			grid1Data[i].data.aae160=(response.data[i])[9];
  			grid1Data[i].data.aaz001 = (response.data[i])[10];
  			grid1Data[i].data.cae009="";
  			aae135=(response.data[i])[7];
  			
  		
  	}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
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
	
     
     function check(){
     	var store = odin.ext.getCmp('grid1').store;
	  	var mark=false;
		for(var i=0;i<store.getCount();i++){
		  	rs=store.getAt(i);
		  	if(rs.get('check')==true){
				  mark=true;
		  	}
		}
		if(mark){
	        var gridJson = odin.getGridJsonData("grid1"); 
	        getError(gridJson,getErrorSuccess,null);  
 			
		}else{
			alert("先勾选再审查！！！");
		}
    }

     function getErrorSuccess(response){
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
  			data[i].data.cae005=response.data[i].cae005;
  			data[i].data.eac001=response.data[i].eac001;
  			data[i].data.aac001=response.data[i].aac001;
  			data[i].data.aab001=response.data[i].aab001;
  			data[i].data.aab004=response.data[i].aab004;
  			data[i].data.aaz001=response.data[i].aaz001;
  			data[i].data.aac003=response.data[i].aac003;
  			data[i].data.aae135=response.data[i].aae135;
  			data[i].data.aae035=response.data[i].aae035;
  			data[i].data.aae160=response.data[i].aae160;
  			data[i].data.cae009=response.data[i].cae009;
  		}  		
  		
  		store.removeAll();
  		store.add(data); 	 	
  		alert("审查成功!");
     }
     
     function doDbClick(grid1,rowIndex,event){
		var obj ={};
		obj.aaz001 = grid1.store.getAt(rowIndex).get("aaz001");
		obj.aae135 = grid1.store.getAt(rowIndex).get("aae135");		
		var rs=window.showModalDialog(contextPath+"/pages/netdeclare/netinsureterminat/NetPerInsure.jsp",obj,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	}

