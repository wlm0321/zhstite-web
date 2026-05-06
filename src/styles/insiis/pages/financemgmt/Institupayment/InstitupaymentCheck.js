function pay(){
	var begin_pay = document.all.begin_pay.value;
	var end_pay = document.all.end_pay.value;
	monthsendfinanace(begin_pay,end_pay,monthsendfinanaceSucc,null);
}


function monthsendfinanaceSucc(response){
	var count = 0;
	var money = 0.0;
		var adf7Store = Ext.getCmp('adf7list').store;
		if (response.data != null && response.data !='') {
			var adf7Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				adf7Data[i] = new Ext.data.Record({});
				adf7Data[i].data.check = false;
				adf7Data[i].data.ezd001 = response.data[i].ezd001;
				adf7Data[i].data.balanceproject = response.data[i].balanceproject;
				adf7Data[i].data.receaccname = response.data[i].receaccname;
				adf7Data[i].data.recebankacc = response.data[i].recebankacc;
				adf7Data[i].data.recebanknodename = response.data[i].recebanknodename;
				adf7Data[i].data.money = response.data[i].money;
				count = count + 1;
				money = money + response.data[i].money;

			}
			adf7Store.removeAll();
			adf7Store.add(adf7Data);
		}else{
			adf7Store.removeAll();		
		}
	document.all.count.value = count;
	document.all.money.value =  Math.round(money*100)/100;;
}

function pay2(){
	var begin_pay = document.all.begin_pay.value;
	var end_pay = document.all.end_pay.value;
	monthsendfinanace2(begin_pay,end_pay,monthsendfinanaceSucc2,null);
}

function monthsendfinanaceSucc2(response){
	var count = 0;
	var money = 0.0;
		var adf7Store = Ext.getCmp('adf7list').store;
		if (response.data != null && response.data !='') {
			var adf7Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				adf7Data[i] = new Ext.data.Record({});
				adf7Data[i].data.check = false;
				adf7Data[i].data.ezd001 = response.data[i].ezd001;
				adf7Data[i].data.balanceproject = response.data[i].balanceproject;
				adf7Data[i].data.receaccname = response.data[i].receaccname;
				adf7Data[i].data.recebankacc = response.data[i].recebankacc;
				adf7Data[i].data.recebanknodename = response.data[i].recebanknodename;
				adf7Data[i].data.money = response.data[i].money;
				count = count + 1;
				money = money + response.data[i].money;

			}
			adf7Store.removeAll();
			adf7Store.add(adf7Data);
		}else{
			adf7Store.removeAll();		
		}
	document.all.count.value = count;
	document.all.money.value =  Math.round(money*100)/100;;
}

function query(){
	var aae030=document.all.begin_pay.value;
	var aae031=document.all.end_pay.value;
			var sql="";
		var sql1="";
		
	sql1="select 社保直管人员医疗费用支付+职工医疗保险基金支付+财政离休基金支付+城乡居民医疗基金支付+垫付民政救助 zongji," +
			"社保直管人员医疗费用支付 sbzg,职工医疗保险基金支付 zgyl,财政离休基金支付 czlx," +
			"社保直管人员医疗费用支付+职工医疗保险基金支付+财政离休基金支付 heji1,城乡居民医疗基金支付 cxjm,民政优抚 mzyf," +
			"残联基金 cljj,民政救助 mzjz,垫付民政救助 heji2,医疗机构 yljg,'合计' year from  (Select a.aaz107,"
            +" (Select Aa.Aae044 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) 医疗机构, "
            +" (Select Aa.Aae008 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) aae008,"
            +" (Select Aa.Aae009 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) aae009,"
             +"(Select Aa.Aae010 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) aae010,"
           +"  sum(Nvl(a.akb079, 0) + Nvl(a.ekb009, 0) + Nvl(a.ekb021, 0) +"
           +"      Nvl(a.ekb022, 0)) 次数,"
            +" Sum(Nvl(a.Akb065, 0)) 总费用,"
            +" Sum(Nvl(a.Ekb025, 0)) 自费现金,"
            +" Sum(Nvl(a.Ekb026, 0)) 自负现金,"
           +"  Sum(Nvl(a.Ekb025, 0)) + Sum(Nvl(a.Ekb026, 0)) 合计1,"
          +"   Sum(Decode(a.Eke108,'27',Nvl(a.Akb068, 0) /*+ Nvl(a.Ekb017, 0) +"
           +"             Nvl(a.Ekb003, 0) */+ Nvl(a.Ekb004, 0),"
            +"            0)) 社保直管人员医疗费用支付,"
             
           +"  nvl(Sum(Decode(a.Eke108, '20',"
            +"   (Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +"
             +"                           Nvl(Aa.Ake039, 0) + Nvl(Aa.Ake035, 0) +"
               +"                         Nvl(Aa.Ake026, 0) + Nvl(Aa.ake046, 0)+ Nvl(Aa.Eke024, 0))"
                +"               From Kc25 Aa "
                 +"             Where Aa.Aaz107 = a.Aaz107 "
                   +"             And Aa.eae020 in ('20', '24', '29')"
                   +"             And Aa.eke111 >= a.Aae030 "
                   +"             And Aa.eke111 <= a.Aae031 "
                   +"             And Aa.Akc021 != '31'), 0)),0) - sum(Decode(a.eke108, '20', Nvl(a.ekb020, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.akb070, 0), 0)) - "
           +"   sum(Decode(a.eke108, '20', Nvl(a.akb071, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.ekb028, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.ekb011, 0), 0)) + "
           +"  sum(Decode(a.eke108, '20', Nvl(a.ekb029, 0), 0)) + "
           +"  sum(Decode(a.eke108, '20', Nvl(a.ekb027, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.akb090, 0), 0)) 职工医疗保险基金支付, "
           +"  nvl(Sum(Decode(a.Eke108,'20',(Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +"
           +"   Nvl(Aa.Ake043, 0)) From Kc25 Aa  Where Aa.Aaz107 = a.Aaz107 And Aa.eae020 in ('20', '24', '29') "
           +"   And Aa.eke111 >= a.Aae030  And Aa.eke111 <= a.Aae031 And Aa.Akc021 = '31'), 0)), 0) +"
           +"  nvl(Sum(Decode(a.Eke108,'20',(Select Sum(Nvl(Aa.Ake032, 0) ) "
           +"    From Kc25 Aa  Where Aa.Aaz107 = a.Aaz107  And Aa.eae020 in ('20', '24', '29')  And Aa.eke111 >= a.Aae030 "
           +"     And Aa.eke111 <= a.Aae031  And Aa.Akc021 != '31'),0)), 0)+Sum(Decode(a.Eke108,'27',  Nvl(a.Ekb017, 0) + Nvl(a.Ekb003, 0), 0)) 财政离休基金支付, "
           +"  nvl(Sum(Decode(a.Eke108,'20',"
           +"  (Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +"
           +" Nvl(Aa.Ake039, 0) + Nvl(Aa.Ake035, 0) + Nvl(Aa.Ake026, 0) + Nvl(Aa.ake046, 0)+ Nvl(Aa.Eke024, 0)) From Kc25 Aa "
           +"  Where Aa.Aaz107 = a.Aaz107  And Aa.eae020 in ('20', '24', '29') And Aa.eke111 >= a.Aae030 "
           +"  And Aa.eke111 <= a.Aae031 And Aa.Akc021 != '31'),0)),0) - sum(Decode(a.eke108, '20', Nvl(a.ekb020, 0), 0)) -"
           +"  sum(Decode(a.eke108, '20', Nvl(a.akb070, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.akb071, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.ekb028, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.ekb011, 0), 0)) + "
           +"  sum(Decode(a.eke108, '20', Nvl(a.ekb029, 0), 0)) + "
           +"  sum(Decode(a.eke108, '20', Nvl(a.ekb027, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.akb090, 0), 0)) + "
           +"  nvl(Sum(Decode(a.Eke108,'20',"
           +"(Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) + Nvl(Aa.Ake043, 0)) From Kc25 Aa "
           +"   Where Aa.Aaz107 = a.Aaz107 And Aa.eae020 in ('20', '24', '29') And Aa.eke111 >= a.Aae030 "
           +"    And Aa.eke111 <= a.Aae031  And Aa.Akc021 = '31'), 0)),0) + "
           +"  nvl(Sum(Decode(a.Eke108,'20',  (Select Sum(Nvl(Aa.Ake032, 0) /*+ Nvl(Aa.Eke024, 0)*/) "
           +"  From Kc25 Aa  Where Aa.Aaz107 = a.Aaz107 And Aa.eae020 in ('20', '24', '29')  And Aa.eke111 >= a.Aae030 "
           +"  And Aa.eke111 <= a.Aae031 And Aa.Akc021 != '31'),  0)),  0) 小计1, "
           +"  Sum(Decode(a.Eke108,'25',Nvl(a.Ekb014, 0) + Nvl(a.Ekb015, 0)+ Nvl(a.Akb068, 0) + Nvl(a.ake046, 0),0)) 城乡居民医疗基金支付, "
           //+"  Sum(Nvl(a.Ekb034, 0) + Nvl(a.Ekb036, 0) + Nvl(a.Ekb016, 0)) 垫付民政救助, "
           +" Sum( Nvl(a.Ekb034, 0)) 民政优抚, Sum( Nvl(a.Ekb036, 0)) 残联基金, Sum( Nvl(a.Ekb016, 0)) 民政救助,Sum(Nvl(a.Ekb034, 0) + Nvl(a.Ekb036, 0) + Nvl(a.Ekb016, 0)) 垫付民政救助, "
           +"  Sum(Decode(a.Eke108,'25',Nvl(a.Ekb014, 0) + Nvl(a.Ekb015, 0) +Nvl(a.Akb068, 0) + Nvl(a.ake046, 0),0)) +"
           +"  Sum(Nvl(a.Ekb034, 0) + Nvl(a.Ekb036, 0) + Nvl(a.Ekb016, 0)) 小计2,"
           +"  Sum(Decode(a.Eke108, '27',Nvl(a.Akb068, 0) + Nvl(a.Ekb017, 0) +Nvl(a.Ekb004, 0) + Nvl(a.Ekb003, 0),0)) + "
           +"  nvl(Sum(Decode(a.Eke108,'20',(Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +Nvl(Aa.Ake039, 0) + Nvl(Aa.Ake035, 0) +"
           +"  Nvl(Aa.Ake026, 0) + Nvl(Aa.ake046, 0)) From Kc25 Aa  Where Aa.Aaz107 = a.Aaz107 And Aa.eae020 in ('20', '24', '29')"
           +"  And Aa.eke111 >= a.Aae030 And Aa.eke111 <= a.Aae031  And Aa.Akc021 != '31'),0)), 0) - sum(Decode(a.eke108, '20', Nvl(a.ekb020, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.akb070, 0), 0)) - sum(Decode(a.eke108, '20', Nvl(a.akb071, 0), 0)) - sum(Decode(a.eke108, '20', Nvl(a.ekb028, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.ekb011, 0), 0)) + sum(Decode(a.eke108, '20', Nvl(a.ekb029, 0), 0)) +sum(Decode(a.eke108, '20', Nvl(a.ekb027, 0), 0)) - "
           +"  sum(Decode(a.eke108, '20', Nvl(a.akb090, 0), 0)) +nvl(Sum(Decode(a.Eke108, '20', "
           +" (Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +Nvl(Aa.Ake043, 0))  From Kc25 Aa"
           +" Where Aa.Aaz107 = a.Aaz107  And Aa.eae020 in ('20', '24', '29') And Aa.eke111 >= a.Aae030 "
           +"  And Aa.eke111 <= a.Aae031  And Aa.Akc021 = '31'), 0)), 0) +"
           +"  nvl(Sum(Decode(a.Eke108, '20',(Select Sum(Nvl(Aa.Ake032, 0) + Nvl(Aa.Eke024, 0)) From Kc25 Aa "
           +"  Where Aa.Aaz107 = a.Aaz107 And Aa.eae020 in ('20', '24', '29') And Aa.eke111 >= a.Aae030 And Aa.eke111 <= a.Aae031  "
           +"  And Aa.Akc021 != '31'), 0)), 0) + Sum(Decode(a.Eke108, '25', Nvl(a.Ekb014, 0) + Nvl(a.Ekb015, 0) +  Nvl(a.Akb068, 0) + Nvl(a.ake046, 0),0)) + "
           +"  Sum(Nvl(a.Ekb034, 0) + Nvl(a.Ekb036, 0) + Nvl(a.Ekb016, 0)) 社保经办支付金额合计, "
           +"  Sum(Decode(a.Eke108, '25', 0, a.Ekb001)) 职工补充保险支付合计, "
           +"  Sum(Decode(a.Eke108, '25', a.Ekb001, 0)) 城乡居民医疗大病保险支付, "
           +"  Sum(Decode(a.Eke108, '25', 0, a.Ekb001)) + "
           +"  Sum(Decode(a.Eke108, '25', a.Ekb001, 0)) 合计2, "
           +"  (Select Aa.aae013 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) aaaaa From Kf20 a Where Eaz002 = '1' "
           +"  And Aaz272 In (Select Aaz272 From Kf20 a, Kb01 b  Where a.Aaz107 = b.Aaz107 And a.Eaz002 = '1' "
           +" and AKB022 = '1' And (a.Ake056 >="+ aae030+")"
           +" And (a.Ake056 <= "+aae031+"))"
           +" And Eke108 In ('20', '25', '27')  And a.Aae016 In ('0', '1') Group By a.Aaz107  union "
      
      +"Select a.aaz107,(Select Aa.Aae044 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) 医疗机构, "
       +"      (Select Aa.Aae008 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) aae008, "
       +"      (Select Aa.Aae009 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) aae009, "
       +"      (Select Aa.Aae010 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) aae010, "
       +"      sum(Nvl(a.akb079, 0) + Nvl(a.ekb009, 0) + Nvl(a.ekb021, 0) +  Nvl(a.ekb022, 0)) 次数,"
       +"      Sum(Nvl(a.Akb065, 0)) 总费用,  Sum(Nvl(a.Ekb025, 0)) 自费现金,Sum(Nvl(a.Ekb026, 0)) 自负现金, "
       +"      Sum(Nvl(a.Ekb025, 0)) + Sum(Nvl(a.Ekb026, 0)) 合计1,"
       +"      Sum(Decode(a.Eke108, '27',Nvl(a.Akb068, 0) + Nvl(a.Ekb017, 0) +Nvl(a.Ekb004, 0) + Nvl(a.Ekb003, 0), 0)) 社保直管人员医疗费用支付, "
       +"   nvl(Sum(Decode(a.Eke108,'20',(Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +Nvl(Aa.Ake039, 0) + Nvl(Aa.Ake035, 0) + "
       +"    Nvl(Aa.Ake026, 0) + Nvl(Aa.ake046, 0)) From Kc25 Aa "
       +"  Where Aa.Aaz107 = a.Aaz107  And Aa.eae020 in ('20', '24', '29') And Aa.eke111 >= a.Aae030 "
       +"   And Aa.eke111 <= a.Aae031 and aa.aaz272 = a.aaz272  And Aa.Akc021 != '31'),  0)),  0) - sum(Decode(a.eke108, '20', Nvl(a.ekb020, 0), 0)) -  "
       +"       sum(Decode(a.eke108, '20', Nvl(a.akb070, 0), 0)) - "
       +"       sum(Decode(a.eke108, '20', Nvl(a.akb071, 0), 0)) - "
       +"       sum(Decode(a.eke108, '20', Nvl(a.ekb028, 0), 0)) - "
       +"       sum(Decode(a.eke108, '20', Nvl(a.ekb011, 0), 0)) + "
       +"       sum(Decode(a.eke108, '20', Nvl(a.ekb029, 0), 0)) + "
       +"       sum(Decode(a.eke108, '20', Nvl(a.ekb027, 0), 0)) - "
       +"       sum(Decode(a.eke108, '20', Nvl(a.akb090, 0), 0)) 职工医疗保险基金支付, "
       +"       nvl(Sum(Decode(a.Eke108, '20', (Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) + Nvl(Aa.Ake043, 0)) "
       +"  From Kc25 Aa Where Aa.Aaz107 = a.Aaz107  And Aa.eae020 in ('20', '24', '29')  And Aa.eke111 >= a.Aae030 "
       +"  And Aa.eke111 <= a.Aae031  and aa.aaz272 = a.aaz272  And Aa.Akc021 = '31'), 0)),  0) + "
       +"  nvl(Sum(Decode(a.Eke108,  '20',(Select Sum(Nvl(Aa.Ake032, 0) + Nvl(Aa.Eke024, 0)) From Kc25 Aa"
       +"    Where Aa.Aaz107 = a.Aaz107  And Aa.eae020 in ('20', '24', '29') And Aa.eke111 >= a.Aae030 "
       +"   And Aa.eke111 <= a.Aae031 and aa.aaz272 = a.aaz272 And Aa.Akc021 != '31'),  0)), 0)/*+Sum(Decode(a.Eke108,'27', + Nvl(a.Ekb017, 0) +Nvl(a.Ekb004, 0) + Nvl(a.Ekb003, 0), 0))*/ 财政离休基金支付,"
       +"  nvl(Sum(Decode(a.Eke108, '20',(Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +"
       +"  Nvl(Aa.Ake039, 0) + Nvl(Aa.Ake035, 0) + Nvl(Aa.Ake026, 0) + Nvl(Aa.ake046, 0)) From Kc25 Aa "
       +"  Where Aa.Aaz107 = a.Aaz107  And Aa.eae020 in ('20', '24', '29')  And Aa.eke111 >= a.Aae030 "
       +"    And Aa.eke111 <= a.Aae031 and aa.aaz272 = a.aaz272  And Aa.Akc021 != '31'),  0)), 0) - sum(Decode(a.eke108, '20', Nvl(a.ekb020, 0), 0)) - "
       +"   sum(Decode(a.eke108, '20', Nvl(a.akb070, 0), 0)) - sum(Decode(a.eke108, '20', Nvl(a.akb071, 0), 0)) - "
       +"  sum(Decode(a.eke108, '20', Nvl(a.ekb028, 0), 0)) -sum(Decode(a.eke108, '20', Nvl(a.ekb011, 0), 0)) + "
       +"  sum(Decode(a.eke108, '20', Nvl(a.ekb029, 0), 0)) + sum(Decode(a.eke108, '20', Nvl(a.ekb027, 0), 0)) - "
       +"  sum(Decode(a.eke108, '20', Nvl(a.akb090, 0), 0)) + nvl(Sum(Decode(a.Eke108, '20', "
       +"   (Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +Nvl(Aa.Ake043, 0)) From Kc25 Aa "
       +"    Where Aa.Aaz107 = a.Aaz107 And Aa.eae020 in ('20', '24', '29')  And Aa.eke111 >= a.Aae030 "
       +"   And Aa.eke111 <= a.Aae031 and aa.aaz272 = a.aaz272 And Aa.Akc021 = '31'),  0)),  0) + "
       +"  nvl(Sum(Decode(a.Eke108, '20', (Select Sum(Nvl(Aa.Ake032, 0) + Nvl(Aa.Eke024, 0))  From Kc25 Aa "
       +"   Where Aa.Aaz107 = a.Aaz107  And Aa.eae020 in ('20', '24', '29')  And Aa.eke111 >= a.Aae030 "
       +"   And Aa.eke111 <= a.Aae031 and aa.aaz272 = a.aaz272 And Aa.Akc021 != '31'), 0)), 0) 小计1, "
       +"   Sum(Decode(a.Eke108, '25',  Nvl(a.Ekb014, 0) + Nvl(a.Ekb015, 0) + Nvl(a.Akb068, 0) + Nvl(a.ake046, 0), "
       +"   0)) 城乡居民医疗基金支付, Sum( Nvl(a.Ekb034, 0)) 民政优抚, Sum( Nvl(a.Ekb036, 0)) 残联基金,Sum( Nvl(a.Ekb016, 0)) 民政救助,Sum(Nvl(a.Ekb034, 0) + Nvl(a.Ekb036, 0) + Nvl(a.Ekb016, 0)) 垫付民政救助, "  
       +"  Sum(Decode(a.Eke108, '25',Nvl(a.Ekb014, 0) + Nvl(a.Ekb015, 0) + Nvl(a.Akb068, 0) + Nvl(a.ake046, 0), 0)) + "
       +" Sum(Nvl(a.Ekb034, 0) + Nvl(a.Ekb036, 0) + Nvl(a.Ekb016, 0)) 小计2,  Sum(Decode(a.Eke108, '27',"
       +" Nvl(a.Akb068, 0) + Nvl(a.Ekb017, 0) + Nvl(a.Ekb004, 0) + Nvl(a.Ekb003, 0), 0)) + "
       +"  nvl(Sum(Decode(a.Eke108, '20', (Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +  Nvl(Aa.Ake039, 0) + Nvl(Aa.Ake035, 0) + "
       +" Nvl(Aa.Ake026, 0) + Nvl(Aa.ake046, 0))  From Kc25 Aa  Where Aa.Aaz107 = a.Aaz107 "
       +"  and Aa.eae020 in ('20', '24', '29')  And Aa.eke111 >= a.Aae030  And Aa.eke111 <= a.Aae031 and aa.aaz272 = a.aaz272 "
       +"  And Aa.Akc021 != '31'),  0)), 0) - sum(Decode(a.eke108, '20', Nvl(a.ekb020, 0), 0)) - "
       +"  sum(Decode(a.eke108, '20', Nvl(a.akb070, 0), 0)) - sum(Decode(a.eke108, '20', Nvl(a.akb071, 0), 0)) -"
       +" sum(Decode(a.eke108, '20', Nvl(a.ekb028, 0), 0)) - sum(Decode(a.eke108, '20', Nvl(a.ekb011, 0), 0)) + "
       +" sum(Decode(a.eke108, '20', Nvl(a.ekb029, 0), 0)) + sum(Decode(a.eke108, '20', Nvl(a.ekb027, 0), 0)) - "
       +"  sum(Decode(a.eke108, '20', Nvl(a.akb090, 0), 0)) + nvl(Sum(Decode(a.Eke108,  '20', (Select Sum(Nvl(Aa.Ake034, 0) + Nvl(Aa.Ake036, 0) +"
       +"  Nvl(Aa.Ake043, 0))  From Kc25 Aa  Where Aa.Aaz107 = a.Aaz107 And Aa.eae020 in ('20', '24', '29') "
       +" And Aa.eke111 >= a.Aae030 And Aa.eke111 <= a.Aae031 and aa.aaz272 = a.aaz272 And Aa.Akc021 = '31'),  0)),  0) + "
       +" nvl(Sum(Decode(a.Eke108, '20',(Select Sum(Nvl(Aa.Ake032, 0) + Nvl(Aa.Eke024, 0)) From Kc25 Aa "
       +"   Where Aa.Aaz107 = a.Aaz107  And Aa.eae020 in ('20', '24', '29')  And Aa.eke111 >= a.Aae030 And Aa.eke111 <= a.Aae031 "
       +"  And Aa.Akc021 != '31'), 0)), 0) + Sum(Decode(a.Eke108,'25', Nvl(a.Ekb014, 0) + Nvl(a.Ekb015, 0) + "
       +"   Nvl(a.Akb068, 0) + Nvl(a.ake046, 0), 0)) + Sum(Nvl(a.Ekb034, 0) + Nvl(a.Ekb036, 0) + Nvl(a.Ekb016, 0)) 社保经办支付金额合计,"
       +" Sum(Decode(a.Eke108, '25', 0, a.Ekb001)) 职工补充保险支付合计, "
       +" Sum(Decode(a.Eke108, '25', a.Ekb001, 0)) 城乡居民医疗大病保险支付, "
       +" Sum(Decode(a.Eke108, '25', 0, a.Ekb001)) +  Sum(Decode(a.Eke108, '25', a.Ekb001, 0)) 合计2, "
       +" (Select Aa.aae013 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) aaaaa  From Kf20 a "
       +" Where Eaz002 = '1' And Aaz272 In (Select Aaz272 From Kf20 a, Kb01 b Where a.Aaz107 = b.Aaz107 And b.aaz107 in ('31010020014','31010020007','31010020002') "
       +"   And a.Eaz002 = '1' and AKB022 = '4' And (a.Ake056 >="+ aae030+")"
       +"   And (a.Ake056 <= "+aae031+"))"
       +"   And Eke108 In ('20', '25', '27') And a.Aae016 In ('0', '1') Group By a.Aaz107"  
       +" union all Select g.aaz107,g.医疗机构,g.AAE008,g.AAE009,g.AAE010,g.次数,g.总费用,g.自费现金,g.自负现金,g.合计1,"
       +" g.老办法基金项 + g.老办法按drgs+g.老办法本地追加+g.老办法异地追加 社保直管人员医疗费用支付,"
       +" g.职工按项目+g.职工按drgs+g.职工本地追加+g.职工异地追加+g.异地drgs金额 职工医疗保险基金支付,"
       +" g.财政离休基金支付,g.老办法基金项 + g.老办法按drgs+g.老办法本地追加+g.老办法异地追加 + g.职工按项目 "
       +" + g.职工按drgs+ g.异地drgs金额 +g.财政离休基金支付+g.职工本地追加+g.职工异地追加 小计1, "
       +" g.居民按项目+ g.居民按drgs+g.居民本地追加 城乡居民医疗基金支付, g.优抚,g.残联,g.民政救助,g.优抚+g.残联+g.民政救助  垫付民政救助,"
       +" g.居民按项目+ g.居民按drgs+g.居民本地追加+g.优抚+g.残联+g.民政救助 小计2,       "
       +" g.老办法基金项 + g.老办法按drgs+g.老办法本地追加+g.老办法异地追加 + g.职工按项目 + g.职工按drgs + g.异地drgs金额 +"
       +" g.财政离休基金支付+g.职工本地追加+g.职工异地追加+g.居民按项目+ g.居民按drgs+g.居民本地追加+g.优抚+g.残联+g.民政救助 社保经办支付金额合计,"
       +" g.职工大病保险支付,g.居民大病保险支付,g.职工大病保险支付+ g.居民大病保险支付 合计2, Null aaa "
       +" From (Select a.aaz107,b.aae044  医疗机构,(Select Aa.Aae008 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) Aae008,"
       +"         (Select Aa.Aae009 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) Aae009,"
       +"         (Select Aa.Aae010 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) Aae010,"
       +"         Sum(Nvl(a.Akb079, 0) + Nvl(a.Ekb009, 0) + Nvl(a.Ekb021, 0) + Nvl(a.Ekb022, 0)) 次数,"
       +"         Sum(Nvl(a.Akb065, 0)) 总费用,Sum(Nvl(a.Ekb025, 0)) 自费现金,Sum(Nvl(a.Ekb026, 0)) 自负现金,"
        +"        Sum(Nvl(a.Ekb025, 0)) + Sum(Nvl(a.Ekb026, 0)) 合计1,"
        +"        Sum(Decode(a.Eke108, '27',Nvl(a.Akb068, 0)/*+Nvl(a.Ekb017, 0) +Nvl(a.Ekb003, 0) */+ Nvl(a.Ekb004, 0) +Nvl(a.Ake046, 0) + Nvl(a.Ekb106, 0),0)) 老办法基金项,"
        +"        Sum(Decode(a.Eke108, '27', Nvl(a.Ekb103, 0), 0)) 老办法按DRGS,"
       +"         Sum(Decode(a.Eke108, '27', Nvl(a.Ekb104, 0), 0)) 老办法本地追加,"
       +"         Sum(Decode(a.Eke108, '27', Nvl(a.Ekb105, 0), 0)) 老办法异地追加,"
       +"         Sum(Decode(a.Eke108,'20',"
       +"                    (Select Sum(Nvl(Aa.Ake038, 0) + Nvl(Aa.Ake046, 0)+ Nvl(Aa.Eke024, 0)) "
       +"                       From Kc25 Aa "
       +"                      Where Aa.Aaz107 = a.Aaz107 "
       +"                        And Aa.Eae020 In ('20', '24', '29') "
       +"                        And Aa.Ake010 >= a.Aae030 "
        +"                       And Aa.Ake010 <= a.Aae031 "
        +"                       And Aa.aaz272 = a.aaz272"
        +"                       And Aa.aka030 = '2' "
        +"                       And Aa.Aka077 In ('0', '1', '2')"
        +"                       And Aa.Akc021 != '31'),0)) +"
        +"        Sum(Decode(a.Eke108, '20',Nvl(a.Akb068, 0) + Nvl(a.Ekb002, 0) +Nvl(a.Ekb005, 0) + Nvl(a.Ekb106, 0),0))"
        +"        -sum(Decode(a.Eke108,'20',Nvl(a.Ekb020, 0) + Nvl(a.Akb070, 0) + Nvl(a.Akb071, 0),0)) "
        +"       - Sum(Decode(a.Eke108, '20', Nvl(a.Ekb028, 0), 0)) -Sum(Decode(a.Eke108, '20', Nvl(a.Ekb011, 0), 0)) +"
        +"        Sum(Decode(a.Eke108, '20', Nvl(a.Ekb029, 0), 0)) +Sum(Decode(a.Eke108, '20', Nvl(a.Ekb027, 0), 0)) -"
        +"        Sum(Decode(a.Eke108, '20', Nvl(a.Akb090, 0), 0)) 职工按项目,"
        +"        Sum(Decode(a.Eke108, '20', Nvl(a.Ekb103, 0), 0)) 职工按DRGS,"
        +"        Sum(Decode(a.Eke108, '20', Nvl(a.Ekb104, 0), 0)) 职工本地追加,"
        +"        Sum(Decode(a.Eke108, '20', Nvl(a.Ekb105, 0), 0)) 职工异地追加,"
        +"        Sum(Decode(a.Eke108, '20', Nvl(a.Ekb108, 0), 0)) 异地DRGS金额,"
        +"        Nvl(Sum(Decode(a.Eke108,'20',"
        +"                       (Select Sum(Nvl(Aa.Ake034, 0) +Nvl(Aa.Ake036, 0) + Nvl(Aa.Ake043, 0))"
        +"                         From Kc25 Aa"
        +"                         Where Aa.Aaz107 = a.Aaz107"
        +"                           And Aa.Eae020 In ('20', '24', '29')"
        +"                           And Aa.Ake010 >= a.Aae030"
        +"                           And Aa.Ake010 <= a.Aae031"
        +"                           And Aa.aaz272 = a.aaz272"
        +"                           And Aa.aka030 ='2'"
        +"                           And Aa.Aka077 In ('0', '1', '2')"
        +"                           And Aa.Akc021 = '31'),0)),0) + Nvl(Sum(Decode(a.Eke108, '20',"
        +"                                (Select Sum(Nvl(Aa.Ake032, 0)/* +Nvl(Aa.Eke024, 0)*/)"
        +"                                   From Kc25 Aa"
        +"                                  Where Aa.Aaz107 = a.Aaz107"
        +"                                    And Aa.Eae020 In ('20', '24', '29')"
        +"                                    And Aa.Ake010 >= a.Aae030"
        +"                                    And Aa.Ake010 <= a.Aae031"
        +"                                    And Aa.aaz272 = a.aaz272"
        +"                                    And Aa.aka030 ='2'"
        +"                                    And Aa.Aka077 In ('0', '1', '2')"
        +"                                    And Aa.Akc021 != '31'),0)),0)"
        +"        +Sum(Decode(a.Eke108, '27',  Nvl(a.Ekb017, 0) + Nvl(a.Ekb003, 0),0)) 财政离休基金支付,"
        +"        Sum(Decode(a.Eke108,'25',Nvl(a.Akb068, 0) + Nvl(a.Ekb014, 0) +Nvl(a.Ekb015, 0) + Nvl(a.Ake046, 0) + Nvl(a.Ekb106, 0), 0)) 居民按项目,"
        +"        Sum(Decode(a.Eke108, '25', Nvl(a.Ekb103, 0), 0)) 居民按DRGS,"
        +"        Sum(Decode(a.eke108,'25',Nvl(a.ekb104,0)+Nvl(a.ekb105,0),0))  居民本地追加,"
        +"        Sum(Nvl(a.Ekb016, 0)) 民政救助,Sum(Nvl(a.Ekb034, 0)) 优抚,Sum(Nvl(a.Ekb036, 0)) 残联,"
        +"        Sum(Decode(a.Eke108,'20', Nvl(a.Eke133, 0))) 职工大病保险支付,"
        +"        Sum(Decode(a.Eke108, '25',Nvl(a.Ekb001, 0) + Nvl(a.Eke133, 0))) 居民大病保险支付"
        +"   From Kf24 a, Kb01 b"
        +"  Where a.Aaz107 = b.Aaz107"
        +"    And a.Eaz002 = '1'"
        +"    And Aaz272 In (Select Aaz272"
        +"             From Kf24 a, Kb01 b"
        +"            Where a.Aaz107 = b.Aaz107"
        +"              And a.Eaz002 = '1'"
        +"             And Akb022 = '1'"
        +"              And (a.Ake056 >= "+ aae030+")"
        +"              And (a.Ake056 <= "+ aae031+"))"
        +"   And Eke108 In ('20', '25', '27')"
        +"    And a.Aae016 In ('0', '1')"
        +"  Group By a.aaz107,b.aae044) g "
        +" union all Select g.aaz107,g.医疗机构,g.AAE008,g.AAE009,g.AAE010,g.次数,g.总费用,g.自费现金,g.自负现金,g.合计1,"
       +" g.老办法基金项 社保直管人员医疗费用支付,"
       +" g.职工基金项 职工医疗保险基金支付,"
       +" g.财政离休基金支付,g.老办法基金项 + g.职工基金项 小计1, "
       +" g.居民基金项 城乡居民医疗基金支付, 0 优抚,0 残联,0 民政救助,0  垫付民政救助,"
       +" g.居民基金项 小计2,       "
       +" g.老办法基金项 + g.居民基金项+g.居民基金项 社保经办支付金额合计,"
       +" 0 职工大病保险支付,0 居民大病保险支付,0 合计2, Null aaa "
       +" From (Select a.aaz107,b.aae044  医疗机构,(Select Aa.Aae008 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) Aae008,"
       +"         (Select Aa.Aae009 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) Aae009,"
       +"         (Select Aa.Aae010 From Kb01 Aa Where Aa.Aaz107 = a.Aaz107) Aae010,"
       +"         Sum(Nvl(a.Akb079, 0)) 次数,"
       +"         Sum(Nvl(a.Akb065, 0)) 总费用,0 自费现金,0 自负现金,"
        +"        0 合计1,"
        +"        Sum(Decode(a.Eke108, '27',Nvl(a.Akc264, 0),0)) 老办法基金项,"
        +"        Sum(Decode(a.Eke108, '20', Nvl(a.Akc264, 0), 0)) 职工基金项," +
        		" 0 财政离休基金支付,"
        +"        Sum(Decode(a.Eke108,'25',Nvl(a.Akc264, 0) , 0)) 居民基金项 "
        +"   From Kf25 a, Kb01 b"
        +"  Where a.Aaz107 = b.Aaz107"
        +"    And a.Eaz002 = '1'"
        +"    And Aaz272 In (Select Aaz272"
        +"             From Kf25 a, Kb01 b"
        +"            Where a.Aaz107 = b.Aaz107"
        +"              And a.aae016 = '1'"
        +"             And Akb022 = '1'"
        +"              And (a.Ake056 >= "+ aae030+")"
        +"              And (a.Ake056 <= "+ aae031+"))"
        +"   And Eke108 In ('20', '25', '27')"
        +"    And a.Aae016 ='1' And a.Akc264 > 0 "
        +"  Group By a.aaz107,b.aae044) g ) ";
       
		    var params = {};
	        params.querySQL = sql1+sql ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('gird2', params);
}


