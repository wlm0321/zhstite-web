

//获取已经存在的接口数据
function doSelect(record){
	document.all.aac001.value=record.aac001;
	document.all.aac003.value=record.aac003;
    document.all.aae135.value=record.aae135;
//	queryInfo(record.aac001,'0','',querySucc,queryFail);
	openApplyInfoList();
}

function openApplyInfoList(){
	var aac001=document.all.aac001.value;
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/simpleinfoquery/ApplyInfoList.jsp?aac001="+aac001,window,"status:no;scroll:yes;dialogWidth:480px;dialogHeight:330px");
	
	if(rs!=null){
		if(rs.hkc001!=null&&rs.hkc001!=""){
			document.all.hkc001.value=rs.hkc001;
		}
		if(rs.hkc142!=null&&rs.hkc142!=""){
			document.all.hkc142.value=rs.hkc142;
		}

		var dto={};
    	dto.hkc001=document.all.hkc001.value;
    	dto.aac001=aac001;
    	dto.flag=null;
    	dto.hkc142=document.all.hkc142.value;
		queryInfo(dto,querySucc,queryFail);
	}else{
		alert("没有选择要查询的核对类型信息!")
		odin.reset();
	}
}

//重新生成接口数据
function query(){
	var aac001=document.all.aac001.value;
	if(aac001==null||aac001==""||aac001==0){
		alert("请先选择人员！");
		return;
	}
	var userlog=odin.doOpLog('');//获取需要保存的操作日志代码
	var dto={};
    	dto.hkc001=document.all.hkc001.value;
    	dto.aac001=aac001;
    	dto.hkc142=document.all.hkc142.value;
    	dto.flag="1";
    	dto.userlog=userlog;
	queryInfo(dto,querySucc,queryFail);
}

//重新生成接口数据
function queryIn(){
	var aac001=document.all.aac001.value;
	if(aac001==null||aac001==""||aac001==0){
		alert("请先选择人员！");
		return;
	}
	var userlog=odin.doOpLog('');//获取需要保存的操作日志代码
	var dto={};
    	dto.hkc001=document.all.hkc001.value;
    	dto.aac001=aac001;
    	dto.hkc142="";
    	dto.flag="";
    	dto.userlog=userlog;
	queryInfo(dto,querySucc,queryFail);
}

function querySucc(response){

	var data=response.data[0].interfaceList;
	var sb_num=0;//社保数据1
	var cg_num=0;//车管所2
	var cg_count=0;
	var fg_num=0;//房管局3
	var fg_count=0;
	var gj_num=0;//公积金4
	var gj_js=0;
	var gs_num=0;//工商局5
	var gs_qyzch='';
	var yh_num=0;//银行6
	for(var i=0;i<data.length;i++){
		if(i==0){
//			document.all.aac003.value=response.data[i].aac003;
//			document.all.aae135.value=response.data[i].aae135;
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
			if(gj_js==null||gj_js==''||gj_js==""||gj_js==0){
				gj_js=data[i].hkc202;
			}else{
				gj_js=gj_js+'/'+data[i].hkc202;
			}
			gj_num=gj_num+1;
		}
		if(data[i].hkc199=="5"){//存在工商局5
			if(gs_qyzch==null||gs_qyzch==''||gs_qyzch==""||gs_qyzch==0){
				gs_qyzch=data[i].hkc201;
			}else{
				gs_qyzch=gs_qyzch+'/'+data[i].hkc201;
			}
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
		document.all.hkc004_count.value='';
	}
	if(fg_num==0){//不存在房管局数据
		odin.setSelectValue("hkc005","2");
		document.all.hkc005_count.value='';
	}
	if(gj_num==0){//不存在公积金数据
		odin.setSelectValue("hkc006","2");
	}else{
		if(gj_js!=null&&gj_js!=""&&gj_js!=0){
			odin.setSelectValue("hkc006","1");
		}else{
			odin.setSelectValue("hkc006","0");
		}
	}
	if(gs_num==0){//不存在工商局数据
		odin.setSelectValue("hkc007","2");
	}else{
		if(gs_qyzch!=null&&gs_qyzch!=""&&gs_qyzch!=0){
			odin.setSelectValue("hkc007","1");
		}else{
			odin.setSelectValue("hkc007","0");
		}
	}
	if(yh_num==0){//不存在银行数据
		odin.setSelectValue("hkc008","2");
	}
	odin.setSelectValue("hkc064","2");
	odin.setSelectValue("hkc065","2");
	queryList();
	
}

function queryFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}

function doReset(){
	odin.reset();
	return;
}

function queryList(){
	var hkc001=document.all.hkc001.value;
	var sql_jtcy="select s.aac003 aac003,s.aae135 aae135,t.hkc001,t.aac001,t.hkc023,t.hkc072,"+
	"t.hkc024,t.hkc025,t.hkc026,t.hkc027,t.hkc028,t.hkc029,t.hkc030,t.hkc031,t.aae044,t.hkc032,"+
	"t.hkc033,t.eac149,t.hkc034,t.hkc035,t.hkc036,t.hkc037,t.hkc073,t.prseno,t.hkc167,t.hkc168,"+
	"t.aac011 from hk02 t,ac01 s where t.aac001=s.aac001 and t.hkc001 in (select hkc001 from hk01 "+
	"where hkc001="+hkc001+" and aae100='1') order by aae135";
	odin.loadPageGridWithQueryParams("grid0",{querySQL:sql_jtcy,sqlType:"SQL"});
	
	var sql_jkxx="select aac003,aae135,"+
		"case when sum(sb_hkc201) is null then '暂无信息' else to_char(sum(sb_hkc201)) end sb_hkc201,"+
       	"case when sum(sb_hkc202) is null then '暂无信息' when sum(sb_hkc202)>0 then '是' else '否' end sb_hkc202,"+
        "case when sum(cg_)=0 then '暂无信息' else (case when sum(cg_num)>0 then '有' else '无' end) end cg_,"+
       	"case when sum(fg_)=0 then '暂无信息' else (case when sum(fg_num)>0 then '有' else '无' end) end fg_,"+
       	"case when sum(gj_)=0 then '暂无信息' else (case when sum(gj_num)>0 then '有' else '无' end) end gj_,"+
       	"case when sum(gs_)=0 then '暂无信息' else (case when sum(gs_num)>0 then '有' else '无' end) end gs_,"+
       	"case when sum(yh_)=0 then '暂无信息' else (case when sum(yh_num)>0 then '有' else '无' end) end yh_,"+
       	"case when sum(cg_)=0 then null else (sum(cg_num)) end cg_num,"+
       	"case when sum(fg_)=0 then null else (sum(fg_num)) end fg_num "+
       	"from (select distinct a.aac003,a.aae135,"+
       	"(select hkc201 from hk30 where hkc199='1' and hkc198=a.hkc198 and hkc199=a.hkc199) sb_hkc201,"+
       	"(select hkc202 from hk30 where hkc199='1' and hkc198=a.hkc198 and hkc199=a.hkc199) sb_hkc202,"+
       	"(select count(1) from hk30 where hkc199='2' and hkc198=a.hkc198 and hkc199=a.hkc199) cg_,"+
       	"(select count(1) from hk30 where hkc199='2' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) cg_num,"+
       	"(select count(1) from hk30 where hkc199='3' and hkc198=a.hkc198 and hkc199=a.hkc199) fg_,"+
       	"(select count(1) from hk30 where hkc199='3' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) fg_num,"+
       	"(select count(1) from hk30 where hkc199='4' and hkc198=a.hkc198 and hkc199=a.hkc199) gj_,"+
       	"(select count(1) from hk30 where hkc199='4' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) gj_num,"+
       	"(select count(1) from hk30 where hkc199='5' and hkc198=a.hkc198 and hkc199=a.hkc199) gs_,"+
       	"(select count(1) from hk30 where hkc199='5' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) gs_num,"+
       	"(select count(1) from hk30 where hkc199='6' and hkc198=a.hkc198 and hkc199=a.hkc199) yh_,"+
       	"(select count(1) from hk30 where hkc199='6' and hkc198=a.hkc198 and hkc199=a.hkc199 and hkc201 is not null) yh_num "+
  		"from hk30 a, hk29 b where a.hkc198 = b.hkc198 and a.aae135=b.aae135 and a.aae100 = '1'"+
   		"and b.hkc001 ="+hkc001+") group by aac003,aae135 order by aae135";
  		//odin.alert(sql_jkxx);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql_jkxx,sqlType:"SQL"});
}


