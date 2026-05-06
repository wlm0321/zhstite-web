

    //////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
	       getOrgInf();	 
        }
    }
	function getOrgInf()
	{
	/*	var date=SysParam.sysdate.format("Ym");
		var aaz001=document.all.aaz001.value;
		var querySQL="select a.aaz308,a.aaz157,a.aaz001,a.aac001,b.eac001,b.aac003,b.aae135,b.aac004," +
				"a.aac040,a.aae012,a.aae140,a.aic020,a.eac108 " +
				"from Ac04 a,Ac01 b where a.eac108='0' and a.aac001=b.aac001 " +
				"and a.aae012 between "+(date.toString().substr(0,4)+'00')*1+" and "+date;
		if(aaz001!=null&&aaz001!='')
			querySQL+=" and a.aaz001="+aaz001;
	 	odin.loadPageGridWithQueryParams("ac04",{querySQL:querySQL,sqlType:"SQL"});*/
	 	var date=SysParam.sysdate.format("Ym");
		var aaz001=document.all.aaz001.value;
		var querySQL="select a.aaz157,a.aaz001,a.aac001,b.eac001,b.aac003,b.aae135,b.aac004," +
				"a.aac040,a.aae140,a.aic020 ,a.AAE036 aae012,numid" +
				" from Ac04fb a,Ac01 b where a.aac001=b.aac001 and a.falg='1' ";
		if(aaz001!=null&&aaz001!='')
			querySQL+=" and a.aaz001="+aaz001;
	 	odin.loadPageGridWithQueryParams("ac04",{querySQL:querySQL,sqlType:"SQL"});	
	}
	/*
	function getSuccess(response)
	{
		var ac04Store=Ext.getCmp("ac04").store;
		var ac04Data=new Array(response.data.length);
		for(var i=0;i<response.data.length;i++)
		{
			ac04Data[i]=new Ext.data.Record({});
			ac04Data[i].data.check=true;	
			ac04Data[i].data.aaz308=response.data[i].aaz308;	
			ac04Data[i].data.aaz157=response.data[i].aaz157;	
			ac04Data[i].data.aaz001=response.data[i].aaz001;	
			ac04Data[i].data.aac001=response.data[i].aac001;	
			ac04Data[i].data.eac001=response.data[i].eac001;	
			ac04Data[i].data.aac003=response.data[i].aac003;	
			ac04Data[i].data.aae135=response.data[i].aae135;	
			ac04Data[i].data.aac004=response.data[i].aac004;	
			ac04Data[i].data.aac040=response.data[i].aac040;	
			ac04Data[i].data.aae012=response.data[i].aae012;	
			ac04Data[i].data.aae140=response.data[i].aae140;	
			ac04Data[i].data.aic020=response.data[i].aic020;	
			ac04Data[i].data.eac108=response.data[i].eac108;	
		}
	  	 ac04Store.removeAll();
	     ac04Store.add(ac04Data);
	}
	*/
	function getTotalInfo()
	{
		getOrgFundPayBase(getInfoSuccess,null);
	}
	function getInfoSuccess(response)
	{
		document.all.allOrg.value=response.data.key;
		document.all.allPerson.value=response.data.value;
	}
	function save()
	{
		odin.ext.getCmp('ac04').stopEditing();
    	odin.getGridJsonData('ac04');
		odin.submit(document.PaymentWageEnableForm,saveSucess,null);
	}
	
	function saveSucess(response)
	{
		alert('启用成功');
		clear();
	}
	
	function clear()
	{
		odin.reset();
	}

