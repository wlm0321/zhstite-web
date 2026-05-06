	var aaz001;
	function getOrgInfo(response){
	  aaz001=document.all.aaz001.value;
	  if(aaz001!=""){
	         findOrgInfo(aaz001,getOrgInfoSuccess,null);
	         getAb58Info(aaz001,getAb58InfoSuccess,null);
	         getAaz306ByAaz001(aaz001,getAaz306ByAaz001Succ,null);
	         getNoAccount(aaz001,getNoAccountSucc,null);
		}
	}
	function orgSearch(){
	   var rs=OrgIntelligentSearch();
	   	getOrgInfo(rs);
	}
	function  getOrgInfoSuccess(response){
		odin.setSelectValue("aab020",response.data.aab020);//经济类型
		odin.setSelectValue("aab023",response.data.aab023);//主管部门
		odin.setSelectValue("aab022",response.data.aab022);//所属行业
		document.all.aae006.value=response.data.aae006;//单位地址
		document.all.aae007.value=response.data.aae007;//邮政编码
		odin.setSelectValue("aab021",response.data.aab021);//隶属关系
		odin.setSelectValue("aab019",response.data.aab019);//单位类型
		document.all.aaz001.value=response.data.aaz001;//组织ID
		document.all.aab003.value=response.data.aab003;//组织机构编码
		//var aaz001=document.all.aaz001.value;
	}
	function getAb58InfoSuccess(response){
	   document.all.aabbbb.value=response.data.aab004;
	   document.all.aae006_reg.value=response.data.aae006;
	   odin.setSelectValue("aab019_reg",response.data.aab019);//单位类型
	   document.all.aae045.value=response.data.aae045;
	   document.all.aae053_reg.value=response.data.aab003;//组织机构编码
	   odin.setSelectValue("aab452",response.data.aab452);
	   document.all.aaz198.value=response.data.aaz198;
	   var data=response.data.aab036.toString();
	   if(response.data.aab036==""){
		   document.all.aab036.value="";
		}else{
		document.all.aab036.value=data.substring(0,4)+"-"+data.substring(4,6)+"-"+data.substring(6,8);
		}
	   document.all.aab038.value=response.data.aab038;
	   document.all.aab002.value=response.data.aab002; 
	   document.all.aaz306.value=response.data.aaz306;
	}
	
	function getNoAccountSucc(response){
		var gridStore=Ext.getCmp("grid1").store;
	        var grid1Data=new Array(response.data.length);
	  	    for(var i=0;i<response.data.length;i++){
	  			grid1Data[i]=new Ext.data.Record({});
	  			grid1Data[i].data.aaa121=(response.data[i]).aaa121;
	  			grid1Data[i].data.aae140=(response.data[i]).aae140;
	  			grid1Data[i].data.aab033=(response.data[i]).aab033;
	  			grid1Data[i].data.eaa035=(response.data[i]).eaa035;
	  			grid1Data[i].data.aab119=(response.data[i]).aab119;
	  			grid1Data[i].data.aae078=(response.data[i]).aae078;
	  			grid1Data[i].data.险种分组=(response.data[i]).aae140;
	  		}  		
	  		gridStore.removeAll();
	  		gridStore.add(grid1Data);
	}
	
	function getAaz306ByAaz001Succ(response){
		document.all.aaz306.value=response.data.aaz306;
	}
	
	function checkAae001(obj){
	       var aae001=document.all.aae001.value;
	       var aae001_new=aae001.substring(0,4)+aae001.substring(5,7)+aae001.substring(8,10);
	       var date=new Date();
	       var year=date.getYear();
	       var month=date.getMonth()+1;
	       var day=date.getDate();
	       if(month<10){
	          month="0"+month;
	       }
	       if(day<10){
	          day="0"+day;
	       }
	       var dateValue=year+""+month+""+day;
	       if((aae001_new-dateValue>0)==true){
	          alert("成立日期不能大于当前日期！");
	          document.all.aae001.value="";
	          return false;
	       }   
	       if(controlDate(obj,aae001.length)==false){
	        document.all.aae001.value="";
	       }  
	}
	function save(){
	  	      if(document.all.aae001.value=="")
	  	    {
	  	       alert("年度不能为空");
	  	       return false;   
	  	    }
	  	      if(document.all.aab341.value=="")
	  	    {
	  	       alert("年检情况不能为空");
	  	       return false;   
	  	    }
	  	     odin.submit(document.inspectRegDTOForm,saveSuccess,null); 
	}
	function saveSuccess(){
	  odin.alert("保存成功",doOther);
	}
	function doOther(){
	   odin.reset();
	}
	function clear(){
		odin.formClear(document.inspectRegDTOForm);
	}
	function query(){}
	function compute(){}

