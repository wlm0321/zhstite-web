var aac001;

function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,doFail);
}



function retriveEab001Succ(response){
	/*var aac001=response.data;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
	}	  
	aac001_old=aac001;
	retrieveArchives(aac001,retrieveArchivesSucc,doFail);*/
	aac001=response.data;
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);

	var eab009=document.all.eab009.value;//所属镇/街道
	var aac004=document.all.aac004.value;//性别
	var aab003=document.all.aab003.value;//
    var aab030=document.all.aab030.value;//
    var aab020=document.all.aab020.value;//
    var aab021=document.all.aab021.value;//
    var aab019=document.all.aab019.value;//
    var cbsj=document.all.cbsj.value;//
    var cbsj_1=document.all.cbsj_1.value;//
    var tbsj=document.all.tbsj.value;//
    var tbsj_1=document.all.tbsj_1.value;//
    var workplace1=document.all.workplace1.value;//
    var aac009=document.all.aac009.value;//
    var aab001=document.all.aab001.value;//
   if(aac001=='' || aac001==null){
		aac001=0;
	}
	 if( aab030=='' ||  aab030==null ||  aab030.length==8){
		aab030='';
	}
	if(aab001=='' || aab001==null){
		aab001=0;
	}

	for(var i=0;i<document.all.workplace1.length;i++){
			if(document.all.workplace1[i].checked){
			var	workplace1 = document.all.workplace1[i].value;
			}
		}
		personQuery(aac001,aab003,aab030,workplace1,aab020,aab021,aac004,eab009,aab019,aac009,cbsj,cbsj_1,tbsj,tbsj_1,aab001,QuerySuccess,doFail);

}
	
function doFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
	
function query(){
	var eab009=document.all.eab009.value;//所属镇/街道
	var aac004=document.all.aac004.value;//性别
	var aab003=document.all.aab003.value;//
    var aab030=document.all.aab030.value;//
    var aab020=document.all.aab020.value;//
    var aab021=document.all.aab021.value;//
    var aab019=document.all.aab019.value;//
    var cbsj=document.all.cbsj.value;//
    var cbsj_1=document.all.cbsj_1.value;//
    var tbsj=document.all.tbsj.value;//
    var tbsj_1=document.all.tbsj_1.value;//
    var workplace1=document.all.workplace1.value;//
    var aac009=document.all.aac009.value;//
    var aab001=document.all.aab001.value;//
  	if(aab001=='' || aab001==null){
		aab001=0;
	}
    
   if(aac001=='' || aac001==null){
		aac001=0;
	}
	 if( aab030=='' ||  aab030==null ||  aab030.length==8){
		aab030='';
	}
	for(var i=0;i<document.all.workplace1.length;i++){
			if(document.all.workplace1[i].checked){
			var	workplace1 = document.all.workplace1[i].value;
			}
		}
		personQuery(aac001,aab003,aab030,workplace1,aab020,aab021,aac004,eab009,aab019,aac009,cbsj,cbsj_1,tbsj,tbsj_1,aab001,QuerySuccess,doFail);

}	
	
function QuerySuccess(response){
	var payFeeLst=response.data;
	var gridItemStore=Ext.getCmp("gridItem").store;
	var itemData = new Array(payFeeLst.length);	
	var aa=0;
	var bb=0;
	var cc= 0;
	var dd =0;
	for(var i=0;i<payFeeLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aab004 = payFeeLst[i].aab004;
				itemData[i].data.aac003 = payFeeLst[i].aac003;		
				itemData[i].data.aae135 = payFeeLst[i].aae135;	
				itemData[i].data.aac004 = payFeeLst[i].aac004;		
				itemData[i].data.aac009 = payFeeLst[i].aac009;
				itemData[i].data.aae030 = payFeeLst[i].aae030;
				itemData[i].data.aae031 = payFeeLst[i].aae031;
				itemData[i].data.ajc093 = payFeeLst[i].ajc093;
				itemData[i].data.aac001 = payFeeLst[i].aac001;
				itemData[i].data.aac009 = payFeeLst[i].aac009;
				itemData[i].data.aac006 = payFeeLst[i].aac006; 
  				itemData[i].data.aae013 = payFeeLst[i].aae013;	
  				itemData[i].data.aab001 = payFeeLst[i].aab001;	
  				itemData[i].data.aae160 = payFeeLst[i].aae160;
  				if( payFeeLst[i].flag==1){
  					aa=aa+1;
  				}
  				if( payFeeLst[i].flag==2){
  					bb=bb+1;
  				}
  				if( payFeeLst[i].flag==3){
  					cc=cc+1;
  				}			
  								
	}
		document.all.townperson.value=aa;
		document.all.countryperson.value=bb;
		document.all.otherperson.value=cc;
		document.all.allperson.value=aa+bb+cc;
		gridItemStore.removeAll();
		gridItemStore.add(itemData);	
	
}	
	
function count(){
		var eab009=document.all.eab009.value;//所属镇/街道
	var aac004=document.all.aac004.value;//性别
	var aab003=document.all.aab003.value;//
    var aab030=document.all.aab030.value;//
    var aab020=document.all.aab020.value;//
    var aab021=document.all.aab021.value;//
    var aab019=document.all.aab019.value;//
    var cbsj=document.all.cbsj.value;//
    var cbsj_1=document.all.cbsj_1.value;//
    var tbsj=document.all.tbsj.value;//
    var tbsj_1=document.all.tbsj_1.value;//
    var workplace1=document.all.workplace1.value;//
    var aac009=document.all.aac009.value;//
    var aab001=document.all.aab001.value;//
   if(aac001=='' || aac001==null){
		aac001=0;
	}
	 if( aab030=='' ||  aab030==null ||  aab030.length==8){
		aab030='';
	}
    if(aab001=='' || aab001==null){
		aab001=0;
	}
	
	for(var i=0;i<document.all.workplace1.length;i++){
			if(document.all.workplace1[i].checked){
			var	workplace1 = document.all.workplace1[i].value;
			}
		}
	
		CountQuery(aac001,aab003,aab030,workplace1,aab020,aab021,aac004,eab009,aab019,aac009,cbsj,cbsj_1,tbsj,tbsj_1,aab001,CountQuerySuccess,doFail);

}	


function CountQuerySuccess(response){
	
		   document.all.allperson.value=response.data.allperson;
	       document.all.townperson.value=response.data.townperson;
	       document.all.countryperson.value=response.data.countryperson;
		   document.all.otherperson.value=response.data.otherperson;
	
}


function expExcelData1(){
		expExcel("gridItem");
	} 	
function ajc090Date(obj){
		var ajc090=document.all.ajc090.value;
		if(controlDate(obj,ajc090.length)==false){
			document.all.ajc090.value="";
		}	
	}	
	

