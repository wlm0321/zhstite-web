function retriveInfo(response){
	var aac001=response.aac001;	   
	document.all.aac001.value=aac001;
	if(aac001!=""){ 
		retrieveArchives(aac001,retrieveArchivesSucc,doFail);
	}
}

function retrieveArchivesSucc(response){
	if(response.data){
		
   		document.all.aab001.value=response.data.aab001;   		 		
   		aab001Change();
		odin.setSelectValue("eae003",response.data.eae003);
		odin.setSelectValue("aic161",response.data.aic161);
		document.all.eae007.value=response.data.eae007;
		if(!(response.data.aic162==null||response.data.aic162=="")){
			document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
		}
		
		document.all.eic022y.value = parseInt(parseInt(response.data.eic022)/12);
		document.all.eic022m.value = parseInt(response.data.eic022)%12;
		
		document.all.aae200y.value = parseInt(parseInt(response.data.aae200)/12);
		document.all.aae200m.value = parseInt(response.data.aae200)%12;
		
		document.all.aae201y.value = parseInt(parseInt(response.data.aae201)/12);
		document.all.aae201m.value = parseInt(response.data.aae201)%12;
		
		odin.setSelectValue("eic071",response.data.eic071);
		
		document.all.eic016y.value = parseInt(parseInt(response.data.eic016)/12);
		document.all.eic016m.value = parseInt(response.data.eic016)%12;
		
		document.all.eic017.value=response.data.eic017; 
		
		odin.setSelectValue("aac019",response.data.aac019);//特殊工种类型
		
		document.all.eac065y.value = parseInt(parseInt(response.data.eac065)/12);
		document.all.eac065m.value = parseInt(response.data.eac065)%12;	
		
		document.all.aae204y.value = parseInt(parseInt(response.data.aae204)/12);
		document.all.aae204m.value = parseInt(response.data.aae204)%12;	
		
		odin.setSelectValue("aaa152",response.data.aaa152);//军转级别
		
		document.all.aac022y.value = parseInt(parseInt(response.data.aac022)/12);
		document.all.aac022m.value = parseInt(response.data.aac022)%12;
		
		document.all.aae203y.value = parseInt(parseInt(response.data.aae203)/12);
		document.all.aae203m.value = parseInt(response.data.aae203)%12;
		
		odin.setSelectValue("eic024",response.data.eic024);//军转干部
		odin.setSelectValue("eic025",response.data.eic025);//53年前入伍
		odin.setSelectValue("eic036",response.data.eic036);//53年前参加工作
		
		if(!(response.data.aae030==null||response.data.aae030=="")){
			document.all.aae030.value=response.data.aae030;
		}
		if(!(response.data.aae031==null||response.data.aae031=="")){
			document.all.aae031.value=response.data.aae031;
		}
		odin.setSelectValue("eic019",response.data.eic019);//缴费类型		
		document.all.eic020y.value = parseInt(parseInt(response.data.eic020)/12);
		document.all.eic020m.value = parseInt(response.data.eic020)%12;
		
		odin.setSelectValue("aaa154",response.data.aaa154);//荣誉级别
		if(!(response.data.aac054==null||response.data.aac054=="")){
			document.all.aac054.value=odin.Ajax.formatDate(response.data.aac054);
		}
		
		odin.setSelectValue("aac014",response.data.aac014);//技术职称
		odin.setSelectValue("aac020",response.data.aac020);//行政职务(级别)
		odin.setSelectValue("aac015",response.data.aac015);//技术等级
		
		document.all.eic009.value=response.data.eic009;
		odin.setSelectValue("aae116",response.data.aae116);
		
		document.all.aic164.value=response.data.aic164;
		document.all.aic165.value=response.data.aic165;
		document.all.aic167.value=response.data.aic167;
		
		odin.setSelectValue("eab009",response.data.eab009);//所属镇/街道
		odin.setSelectValue("eab030",response.data.eab030);//所属社区
		
		odin.setSelectValue("eic072",response.data.eic072);//人员类别(企业)
		odin.setSelectValue("eac152",response.data.eac152);//人员类别(事业)
		
		document.all.eic027y.value = parseInt(parseInt(response.data.eic027)/12);
		document.all.eic027m.value = parseInt(response.data.eic027)%12;
		
		document.all.aae006.value=response.data.aae006;
		document.all.aae007.value=response.data.aae007;
		document.all.aae005.value=response.data.aae005;
		
		odin.setSelectValue("aae008",response.data.aae008);//委托发放银行
		document.all.aae010.value=response.data.aae010;//银行账号
		document.all.eaz049.value=response.data.eaz049;//异地开户银行
		
		odin.setSelectValue("eac115",response.data.eac115);
		odin.setSelectValue("eae035",response.data.eae035);//享受离休二费标志
		odin.setSelectValue("eic035",response.data.eic035);//工商业者身份
			
		document.all.aae013.value=response.data.aae013;
		
		//oldLst=response.data.oldLst;
			
	}	
}


function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}



