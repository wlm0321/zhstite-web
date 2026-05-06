
var fileNameSim = "结算记录导出";
var sheetNameSim ="结算记录导出";
var querySQLSim = "";
var DCML="";
var DCMX="";


function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
function query(){
	Ext.getCmp("grid").store.removeAll();
	var querySQL="";
	var querySQL2="select null aka077,null aaz217,null aae283,null aac003,null eac001,null aae135,null aac004,null nianling," +
			" null ekc005,null aaz216,null akc194,null eke130,null eke131," +
			" sum(b.akc264) akc264,sum(b.akb067) akb067,sum(b.elc007-b.ake029) sbzf,sum(b.ake029) ake029,sum(elc007) elc007," +
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='001'),0)) cw," +	//床位费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='002'),0)) jc," +	//检查费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='003'),0)) fs," +	//放射费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='004'),0)) hy," +	//化验费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='005'),0)) zhil," +	//治疗费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='006'),0)) sx," +	//输血费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='007'),0)) sy," +	//输氧费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='008'),0)) ss," +	//手术费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='009'),0)) mz," +	//麻醉费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='010'),0)) cl," +	//材料费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='011'),0)) hl," +	//护理费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='012'),0)) gh," +	//挂号费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='013'),0)) zhenl," +	//诊疗费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='014'),0)) zs," +	//注射费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='099'),0)) qt," +	//其他费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='100'),0)) xy," +	//西药费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='200'),0)) zchengy,"+//中成药费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='300'),0)) zcaoy," +	//中草药费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('002','003','004','005','006','007','008','009','014')),0)) jczl," +	//检查治疗费
			" sum(nvl((select sum(eke050+eke051) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='010'),0)) mlncl," +	//目录内材料费
			" sum(nvl((select sum(eke053-(eke050+eke051)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='010'),0)) mlwcl," +	//目录外材料费
			" sum(nvl((select sum(eke050+eke051) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('002','003','004','005','006','007','008','009','014')),0)) mlncjzl,"+//目录内检查治疗费
			" sum(nvl((select sum(eke053-(eke050+eke051)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('002','003','004','005','006','007','008','009','014')),0)) mlwcjzl," +//目录外检查治疗费
			" sum(nvl((select sum(eke050+eke051) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='001'),0)) mlnfwss," +//目录内服务设施费
			" sum(nvl((select sum(eke053-(eke050+eke051)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='001'),0)) mlwfwss," +//目录外服务设施费
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0)) yp," +	//药品费
			" sum(nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0)) mlnyp," +	//目录内药品费
			" sum(nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0)) mlwyp," +	//目录外药品费
			" sum(nvl((select sum(eke050) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0)) jlyp," +	//甲类药品
			" sum(nvl((select sum(eke051) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0)) ylyp," +	//乙类药品
			" sum(nvl((select sum(eke053-(eke050+eke051)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0)) flyp," +	//非类药品
			" sum(nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0)) zl," +	//诊疗费
			" sum(nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0)) mlnzl, " +	//目录内诊疗费
			" sum(nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0)) mlwzl, " +	//目录外诊疗费
			" sum(nvl((select sum(eke050) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0)) jlzl," +	//甲类诊疗
			" sum(nvl((select sum(eke051) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0)) ylzl," +	//乙类诊疗
			" sum(nvl((select sum(eke053-(eke050+eke051)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0)) flzl," +	//非类诊疗
			" null eae020,null akc021,null aka130,null aka030" +
			" from kc29 a,kc25 b,ac01 c " +
			" where a.aaz218=b.aaz218 and a.aac001=c.aac001 and a.aaz217=b.aaz217 and b.aae140='20' ";
			
	var querySQL1="select b.aka077,b.aaz217,b.aae283,c.aac003,c.eac001,c.aae135,c.aac004," +
			" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) nianling,a.ekc005,b.aaz216," +
			" to_char(b.akc194,'YYYY-MM-dd hh24:mi:ss') akc194,to_char(a.eke130,'YYYY-MM-DD') eke130, to_char(a.eke131,'YYYY-MM-DD') eke131," +
			" b.akc264,b.akb067,(b.elc007-b.ake029) sbzf,b.ake029,b.elc007," +
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='001'),0) cw," +	//床位费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='002'),0) jc," +	//检查费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='003'),0) fs," +	//放射费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='004'),0) hy," +	//化验费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='005'),0) zhil," +	//治疗费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='006'),0) sx," +	//输血费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='007'),0) sy," +	//输氧费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='008'),0) ss," +	//手术费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='009'),0) mz," +	//麻醉费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='010'),0) cl," +	//材料费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='011'),0) hl," +	//护理费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='012'),0) gh," +	//挂号费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='013'),0) zhenl," +	//诊疗费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='014'),0) zs," +	//注射费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='099'),0) qt," +	//其他费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='100'),0) xy," +	//西药费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='200'),0) zchengy,"+//中成药费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='300'),0) zcaoy," +	//中草药费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('002','003','004','005','006','007','008','009','014')),0) jczl," +	//检查治疗费
			" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='010'),0) mlncl," +	//目录内材料费
			" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='010'),0) mlwcl," +	//目录外材料费
			" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('002','003','004','005','006','007','008','009','014')),0) mlncjzl,"+//目录内检查治疗费
			" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('002','003','004','005','006','007','008','009','014')),0) mlwcjzl," +//目录外检查治疗费
			" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='001'),0) mlnfwss," +//目录内服务设施费
			" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='001'),0) mlwfwss," +//目录外服务设施费
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) yp," +	//药品费
			" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) mlnyp," +	//目录内药品费
			" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) mlwyp," +	//目录外药品费
			" nvl((select sum(eke050) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) jlyp," +	//甲类药品
			" nvl((select sum(eke051) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) ylyp," +	//乙类药品
			" nvl((select sum(eke053-(eke050+eke051)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) flyp," +	//非类药品
			" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) zl," +	//诊疗费
			" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) mlnzl, " +	//目录内诊疗费
			" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) mlwzl, " +	//目录外诊疗费
			" nvl((select sum(eke050) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) jlzl," +	//甲类诊疗
			" nvl((select sum(eke051) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) ylzl," +	//乙类诊疗
			" nvl((select sum(eke053-(eke050+eke051)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) flzl," +	//非类诊疗
			" b.eae020,b.akc021,b.aka130,b.aka030" +	
			" from kc29 a,kc25 b,ac01 c" +	
			" where a.aaz218=b.aaz218 and a.aac001=c.aac001 and a.aaz217=b.aaz217 and b.aae140='20' ";
	DCML= 
		"select sbp_public.f_Get_Codeview('AKA077',b.aka077)	退费标志," + 
		" c.aac003		姓名 ," + 
		" c.eac001   	社保编号," + 
		" c.aae135   	身份证," + 
		" sbp_public.f_Get_Codeview('AAC004',  c.aac004)		性别 ," + 
		" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) 年龄," + 
		" a.ekc005		临床诊断  ," + 
		" b.aaz216 		结算流水号," + 
		" to_char(b.akc194,'YYYY-MM-dd hh24:mi:ss') 结算时间," + 
		" b.ake010 		结算日期," + 
		" to_char(a.eke130,'YYYY-MM-DD') 开始时间," + 
		" to_char(a.eke131,'YYYY-MM-DD') 结束时间," + 
		" b.akc264		总费用," + 
		" b.akb067		现金支付," + 
		" (b.elc007-b.ake029) 社保支付 ," + 
		" b.ake029		补充支付," + 
		" b.elc007		合计支付," + 
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='001'),0) 床位费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='002'),0) 检查费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='003'),0) 放射费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='004'),0) 化验费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='005'),0) 治疗费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='006'),0) 输血费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='007'),0) 输氧费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='008'),0) 手术费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='009'),0) 麻醉费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='010'),0) 材料费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='011'),0) 护理费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='012'),0) 挂号费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='013'),0) 诊疗费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='014'),0) 注射费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='099'),0) 其他费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='100'),0) 西药费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='200'),0) 中成药费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='300'),0) 中草药费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('002','003','004','005','006','007','008','009','014')),0) 检查治疗费,"+
		" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='010'),0) 目录内材料费,"+
		" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='010'),0) 目录外材料费,"+
		" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('002','003','004','005','006','007','008','009','014')),0) 目录内检查治疗费,"+
		" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('002','003','004','005','006','007','008','009','014')),0) 目录外检查治疗费,"+
		" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='001'),0) 目录内服务设施费,"+
		" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063='001'),0) 目录外服务设施费,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) 药品费,"+
		" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) 目录内药品费,"+
		" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) 目录外药品费,"+
		" nvl((select sum(eke050) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) 甲类药品,"+
		" nvl((select sum(eke051) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) 乙类药品,"+
		" nvl((select sum(eke053-(eke050+eke051)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 in('100','200','300')),0) 非类药品,"+
		" nvl((select sum(eke053) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) 诊疗费,"+
		" nvl((select sum(eke053-(eke052+eke022)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) 目录内诊疗费,"+
		" nvl((select sum(eke052+eke022) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) 目录外诊疗费,"+
		" nvl((select sum(eke050) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) 甲类诊疗,"+
		" nvl((select sum(eke051) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) 乙类诊疗,"+
		" nvl((select sum(eke053-(eke050+eke051)) from kc28 where aaz216=b.aaz216 and aae283=b.aae283 and aka063 not in('100','200','300')),0) 非类诊疗,"+
		" sbp_public.f_Get_Codeview('EAE020',  b.eae020)		险种类型," + 
		" sbp_public.f_Get_Codeview('AKC021',  b.akc021)		待遇类别," + 
		" sbp_public.f_Get_Codeview('AKA130',  b.aka130)		业务类型," +
		" sbp_public.f_Get_Codeview('AKA030',  b.aka030)		结算类型" +
		" from kc29 a,kc25 b,ac01 c" +
		" where a.aaz218=b.aaz218 and c.aac001=a.aac001 and a.aaz217=b.aaz217 and b.aae140='20' ";
			
	DCMX=
		"select f.aab001 	单位编码," +
		" g.aab004   		工作单位 ," + 
		" decode(k.eaz025,'5','黑','6','灰','7','白','8','重','无') 限制类型," +
		" c.eac001 			社保编码 ," +
		" c.aae135 			身份证," +
		" c.aac003 			姓名 ," +
		" sbp_public.f_Get_Codeview('AAC004',  c.aac004)         性别 ," + 
		" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) 年龄," + 
		" a.ekc005   		诊断疾病  ," + 
		" sbp_public.f_Get_Codeview('EAE020',  b.eae020)         险种," + 
		" sbp_public.f_Get_Codeview('AKC021',  b.akc021)         待遇类别," + 
		" sbp_public.f_Get_Codeview('AKA130',  b.aka130)         报销类型," + 
		" e.eke093           处方号        ," +
		" sbp_public.f_Get_Codeview('AKA063',  e.aka063)         收费类别," + 
		" sbp_public.f_Get_Codeview('AKA065',  e.aka065)         自负分类," + 
		" e.ake001           中心编码      ," + 
		" e.ake005           医院编码      ," + 
		" v.ake002           中心名称      ," + 
		" e.ake006           医院名称      ," + 
		" e.aka070           剂型          ," + 
		" e.aka074           规格          ," + 
		" e.aka067           单位          ," + 
		" to_char(e.eke112,'YYYY-MM-dd hh24:mi:ss')           费用发生时间   ," +
		" to_char(e.aae036,'YYYY-MM-dd hh24:mi:ss')           费用上传时间   ," +
		" e.eke056           贴数          ," +
		" e.aka068           单价          ," + 
		" e.akc226           数量          ," + 
		" e.aae019           金额          ," + 
		" e.eke062           超限自费       ," + 
		" (case when e.aka065=2 then e.aka069 when e.aka065=12 then e.aka069 else 0 end)        自负比例      	," + 
		" (case when e.aka065=2 then e.akc228 when e.aka065=12 then e.akc228 else 0 end)        自负金额      	," + 
		" (case when e.aka065=2 then 0 when e.aka065=12 then 0 else e.aka069 end)               自费比例      	," + 
		" (case when e.aka065=2 then e.akc268+e.eke109 when e.aka065=12 then e.akc268+e.eke109 else e.eke022 end)  自费金额  		," + 
		" (e.aae019-e.eke022) 	可报金额  ,"+
		" v.aka043			招标通用名	,"+
		" v.aka061			招标商品名	,"+
		" v.aka074			招标规格		,"+
		" v.aka041			招标转换比	,"+
		" v.eke001			招标生产厂家	,"+
		" e.ake006   		医院名称      ,"+
		" e.ake006			医院商品名	,"+
		" e.aka070    		医院剂型      ,"+
		" e.aka074			医院规格		,"+
		" null				医院包装量	,"+
		" e.eke001			医院生产厂家	,"+
		" a.aae044  		就诊医院  	,"+
		" a.ake023  		就诊科室  	,"+
		" v.aae013			限制内容		 "+
		" from kc22 e,kc25 b,kc29 a,ac01 c,ab01 f,ae10 g,kc53 k,v_ka02ka03 v " +
		" where b.aaz216=e.aaz216 and b.aae283=e.aae283 and a.aaz217=b.aaz217 and b.aka077='0' " +
		" and c.aac001=b.aac001 and c.aac001=a.aac001 and f.aaz001=b.aaz001 and g.aaz001=f.aaz001"+
		" and k.aac001(+)=a.aac001 and k.eaa033(+)<=a.eke130 and k.eaa034(+)>=a.eke130 and k.aae016(+)='1' and k.eaz026(+)='1' " +
		" and v.ake001=e.ake001 and v.ake003=e.ake003";
			
	if(document.all.aaz107.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and b.aaz107 = "+document.all.aaz107.value;
	}
	var aae030bg=document.all.aae030bg.value;
	if(aae030bg.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and b.ake010 >= " + aae030bg.toString().replace(/(-)/g,"");
	}
	var aae030ed=document.all.aae030ed.value;
	if(aae030ed.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and b.ake010 <= " + aae030ed.toString().replace(/(-)/g,"");
	}
	var aka077=document.all.aka077.value;
	if(aka077!=''&&aka077!=null){
		querySQL=querySQL+" and b.aka077 like '%"+aka077 +"%'";
	}
	var aka030=document.all.aka030.value;
	if(aka030!=''&&aka030!=null){
		if (aka030=='1' ){
			querySQL=querySQL+" and b.aka030 = '"+aka030+"' ";
		}else{
			if(aka030=='2'){
				querySQL=querySQL+" and b.aka030 = '"+aka030+"' and b.aaz107 in(select aaz107 from kb01 where akb022='1') ";
			} 
			else if(aka030=='3'){
		 		querySQL=querySQL+" and b.aaz107 like '3304%' and b.aka030='2' and b.aaz107 in(select aaz107 from kb01 where akb022='5') ";
		 	}else{
		 		querySQL=querySQL+" and b.aaz107 not like '3304%' and b.aka030='2' and b.aaz107 in(select aaz107 from kb01 where akb022='6') ";
		 	}  	
		}
	}
	if(document.all.eac001.value){
		querySQL=querySQL+" and c.eac001 = '"+document.all.eac001.value+"'";
	}
	if(document.all.aaz216s.value){
		querySQL=querySQL+" and b.aaz216="+document.all.aaz216s.value+" ";
	}
	var eae020=document.all.eae0201.value.replace(/(-)/g,"");
	if(eae020.length>0){
		if(eae020=='22'){
			querySQL=querySQL+" and b.eae020 in('20','24') and b.akc021<>'31' ";
		}else if(eae020=='33'){
	 		querySQL=querySQL+" and b.eae020 in('20','24') ";
		}else if(eae020=='42'){
			querySQL=querySQL+" and b.eae020 in('20','24','29') and b.akc021<>'31' ";
		}else if(eae020=='43'){
	 		querySQL=querySQL+" and b.eae020 in('20','24','29') ";
		}else if(eae020=='44'){
			querySQL=querySQL+" and b.eae020 in('20','24','29','27') and b.akc021<>'31' ";
		}else if(eae020!='31'){
	 		querySQL=querySQL+" and b.eae020='"+eae020+"' and b.akc021<>'31'";
		}else{
	 		querySQL=querySQL+" and b.akc021 = '31'";	
		}
	}
    var sql9="";
    var sql10="";
    var ywlx=document.all.ywlx.value;
    var aka042=document.all.aka042.value;
    if(ywlx!=null&&ywlx!=""){
	 	if(ywlx=='1'){
	 		sql9=" '11','12','13','14','17','18','19'  ";
	 	}
	    if(ywlx=='2'){
	    	sql9=" '21','22','23','24','25','27','28','29'  ";
	    	sql10="and a.aka042="+aka042;
	    }
	    if(ywlx=='3'){
	    	sql9=" '15','16'  ";//门诊规定病
	    }
	    if(ywlx=='4'){
	    	sql9=" '26' "; //家庭病床
	    }   
	    querySQL=querySQL+" and b.aka130 in("+sql9+") "+sql10;  
    }
 	document.all.aaz216.value="";
 	document.all.aae283.value="";
 	DCML += querySQL+" order by b.akc194 desc ";
 	DCMX += querySQL+" order by b.aac001,b.akc194 desc ";
 	querySQL=querySQL2+querySQL+" union all "+querySQL1+querySQL+" order by akc194 desc ";
 	//document.all.qq.value=querySQL;
	odin.loadPageGridWithQueryParams("grid",{querySQL:querySQL,sqlType:"SQL"});
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.aae030bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function costList(costlist,params,record,rowIndex){
	var row= rowIndex;
	var aae283=record.data.aae283;
	var aaz216=record.data.aaz216;
	var eae020=record.data.eae020;
	var aka130=record.data.aka130;
	var fla='结算单';
	if(aaz216==null){
		fla="";
	}
    return	"<a href='javascript:showDetail1("+aaz216+"," +aka130+","+eae020+","+aae283+")'>"+fla+"</a>";	
}

function showDetail1(aaz216 ,aka130,eae020,aae283){
	if(aaz216==null){
		alert("该列为统计列");
		return;
	}
    if(aka130=='12'||aka130=='13'||aka130=='14'||aka130=='17'||aka130=='11'){
  		if(eae020=='27'){
  			odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
  		}else { 
  			odin.billPrint("JX03010002","","JSID "+aaz216+" JSCXH " +aae283,true);
  		}
  	}else if(aka130=='21'||aka130=='15'||aka130=='23'||aka130=='26'||aka130=='27'||aka130=='28'){
  			if(eae020=='27'){
  				odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
  			}else {
  				odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH " +aae283,true);
  			}
	}
	else{ 
		odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH "+aae283,true);
	}
}
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data	;
	var aaz216 =ds.itemAt(rowIndex).get("aaz216");
	document.all.aaz216.value=aaz216;
	var aae283=ds.itemAt(rowIndex).get("aae283");
	document.all.aae283.value=aae283;
	var sql=" select aaz214,aaz217,aaz216,aae283,aka063,eke050,eke051,eke052,eke022, aae013,eke053 from kc28 where aaz216= "+aaz216+" and aae283="+aae283;
	sql=sql+" union all select null,null,null,null,'合计',sum(nvl(eke050,0)) eke050 ,sum(nvl(eke051,0))eke051,sum(nvl(eke052,0))eke052,sum(nvl(eke022,0))eke022, null,sum(nvl(eke053,0))eke053 from kc28 where aaz216= "+aaz216+" and aae283="+aae283;
	  
	var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
	odin.loadPageGridWithQueryParams('grid2', params);
}
function click (){
	if(document.all.aaz216.value=="" ){
		alert("请先选择费用");
		return;
	}
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+document.all.aaz216.value+"&aae283="+document.all.aae283.value+"&aka063=null"  ,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
}
function expPersonInfo(){
	fileNameSim = "结算记录导出";
	sheetNameSim = "结算记录导出";
	querySQLSim = DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}
function expMyExcelMX(){
	fileNameSim = "导出全部明细信息";
	sheetNameSim = "导出全部明细";
	querySQLSim = DCMX;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
	
	

