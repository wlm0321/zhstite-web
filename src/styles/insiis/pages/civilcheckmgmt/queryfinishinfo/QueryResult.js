var tab=null;
function beforeTabChange(tabPanel,newTab,currentTab){
   if(newTab.getId()=="tab2"){//核对信息
        tab="tab2";
    	var hkc001=document.all.hkc001.value;
    	var aac001=document.all.aac001.value;
        if(hkc001!=null&&hkc001!=""){
        	iframe.location.href=contextPath+"/pages/civilcheckmgmt/queryresults/QueryEntryInfo.jsp?hkc001="+hkc001+"&aac001="+aac001;
        }else{
        	iframe.location.href=contextPath+"/pages/civilcheckmgmt/queryresults/QueryEntryInfo.jsp?hkc001=-1&aac001=-1";
        }
    }   
    if(newTab.getId()=="tab3"){//申请信息
    	var hkc001=document.all.hkc001.value;
    	var aac001=document.all.aac001.value;
        tab="tab3";
        if(hkc001!=null&&hkc001!=""){
        	iframe2.location.href=contextPath+"/pages/civilcheckmgmt/queryresults/QueryApplyInfo.jsp?hkc001="+hkc001+"&aac001="+aac001;
        }else{
        	iframe2.location.href=contextPath+"/pages/civilcheckmgmt/queryresults/QueryApplyInfo.jsp?hkc001=-1&aac001=-1";
        }
    }    
}

function doSelect(record){
	document.all.aac001.value=record.aac001;
	takeHkc001(record.aac001,takeHkc001Succ,takeHkc001Fail);
	
}

function takeHkc001Succ(response){
	document.all.hkc001.value=response.data;
	var aac001=document.all.aac001.value;
	queryInfo(aac001,'0',querySucc,queryFail);
}
function takeHkc001Fail(response){
	
}

function querySucc(response){
	alert("查询成功！");
	/*var data=response.data;
	var sb_num=0;//社保数据1
	var cg_num=0;//车管所2
	var fg_num=0;//房管局3
	var gj_num=0;//公积金4
	var gs_num=0;//工商局5
	var yh_num=0;//银行6
	for(var i=0;i<data.length;i++){
		if(i==0){
			document.all.aac003.value=response.data[i].aac003;
			document.all.aae135.value=response.data[i].aae135;
		}
		if(data[i].hkc199=="1"){//存在社保数据
			if(data[i].hkc201!=null&&data[i].hkc201!=""&&data[i].hkc201!=0){//存在养老金
				odin.setSelectValue("hkc002","1");
			}else{
				odin.setSelectValue("hkc002","0");
			}
			if(data[i].hkc202!=null&&data[i].hkc202!=""&&data[i].hkc202!=0){//存在在发失业金额
				odin.setSelectValue("hkc003","1");
			}else{
				odin.setSelectValue("hkc003","0");
			}
			sb_num=sb_num+1;
		}
		if(data[i].hkc199=="2"){//存在车管所2
			cg_num=cg_num+1;
		}
		if(data[i].hkc199=="3"){//存在房管局3
			fg_num=fg_num+1;
		}
		if(data[i].hkc199=="4"){//存在公积金4
			gj_num=gj_num+1;
		}
		if(data[i].hkc199=="5"){//存在工商局5
			gs_num=gs_num+1;
		}
		if(data[i].hkc199=="6"){//存在银行6
			yh_num=yh_num+1;
		}
	}
	if(sb_num==0){//不存在养老数据
		odin.setSelectValue("hkc002","2");
		odin.setSelectValue("hkc003","2");
	}
	if(cg_num==0){//不存在车管所2数据
		odin.setSelectValue("hkc004","2");
	}
	if(fg_num==0){//不存在房管局数据
		odin.setSelectValue("hkc005","2");
	}
	if(gj_num==0){//不存在公积金数据
		odin.setSelectValue("hkc006","2");
	}
	if(gs_num==0){//不存在工商局数据
		odin.setSelectValue("hkc007","2");
	}
	if(yh_num==0){//不存在银行数据
		odin.setSelectValue("hkc008","2")
	}
	odin.setSelectValue("hkc064","2")
	odin.setSelectValue("hkc065","2")*/
	
}

function queryFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}


