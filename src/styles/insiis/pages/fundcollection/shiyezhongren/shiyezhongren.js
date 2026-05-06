var grid1;//grid1数据
var grid2;//grid2数据
var grid3;//grid3数据
var grid4;//grid4数据
var grid5;
var grid;
var aaaa1=0 ;//标记
var aaaa2=0 ;//标记
var aaaa3=0 ;//标记
var aaaa4=0 ;//标记
var aaaa5=1 ;//标记
var aaaa6=0 ;//标记
var ddd=new Array();
function save(){
	if(grid5){	
		grid=new Array();
		for(var i=0;i<grid5.length;i++){
			var aa={};
			if(grid5[i].check==false){
				continue;
			}
			for (k in grid5[i]){
				aa[k]=grid5[i][k];
				}
				grid.push(aa);
			}

		var store = Ext.util.JSON.encode(grid);			
		document.all.gridData.value=store;
		odin.submit(ShiYeZhongRenFrom,saveSucc,saveFild);
	}else {
		alert("请生成数据");
	}
}
function saveSucc(){
	alert("修改成功");
	odin.reset();
}
function saveFild(){
	alert("修改失败");
	//odin.reset();
}
function clear(){
	odin.reset();
}

function getPersonInfo(recode){
	document.all.aac001.value=recode.aac001;
	document.all.aae135.value=recode.aae135;
	document.all.eac001.value=recode.eac001;
	document.all.aac003.value=recode.aac003;
	document.getElementById("div2").style.marginTop = '80px';
	getAc20(recode.aac001,null,getAc20Succ,null);
	//getGrid1();
	opergrid3();
	//getGrid4();	
}
function getAc20Succ(response){
	for(var i=0;i<response.data.length;i++){
		if(response.data[i].aae140=='10'){
			document.all.aaz159_10.value=response.data[i].aaz159;
			document.all.aaz157_10.value=response.data[i].aaz157;
			document.all.aaz001_10.value=response.data[i].aaz001;
		}
		if(response.data[i].aae140=='11'){
			document.all.aaz159_11.value=response.data[i].aaz159;
			document.all.aaz157_11.value=response.data[i].aaz157;
			document.all.aaz001_11.value=response.data[i].aaz001;
		}
	}
	if(!document.all.aaz159_11.value){
		alert("改人员缺少事业险种");
	}
	if(!document.all.aaz159_10.value){
		alert("改人员缺少企业险种");
	}
}
function getGrid1_sy(){
	var sql="select aae140,aab001,max(aae003) aae042, min(aae003) aae041,floor(aae003/100) aae001,sum(eac003) eac003,sum(aic020) aic020,sum(aae020) aae020,sum(aae021) aae021,sum(aae022) aae022,";
	sql+="sum(aae023) aae023,sum(aae024) aae024,sum(aae025) aae025,sum(aae026) aae026,sum(aae027) aae027,sum(aae028) aae028,sum(aae029) aae029,";
	sql+="sum(aae058) aae058 from ac43,ab01 where aae140='11' and ac43.aaz001=ab01.aaz001 and aae017='0'  and aac001="+document.all.aac001.value;
	sql+=" group by floor(aae003/100),aae140,aab001,aic020 order by floor(aae003/100)";
	//odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
	grid1=setGridValue("grid1");
}
function getGrid1_qy(){
	var sql="select aae140,aab001,max(aae003) aae042, min(aae003) aae041,floor(aae003/100) aae001,sum(eac003) eac003,sum(aic020) aic020,sum(aae020) aae020,sum(aae021) aae021,sum(aae022) aae022,";
	sql+="sum(aae023) aae023,sum(aae024) aae024,sum(aae025) aae025,sum(aae026) aae026,sum(aae027) aae027,sum(aae028) aae028,sum(aae029) aae029,";
	sql+="sum(aae058) aae058 from ac43,ab01 where aae140 ='10' and ac43.aaz001=ab01.aaz001 and aae017='0'  and aac001="+document.all.aac001.value;
	sql+=" group by floor(aae003/100),aae140,aab001,aic020 order by floor(aae003/100)";
	//odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
	grid1=setGridValue("grid1");
}
function getGrid1_qb(){
	var sql="select aae140,aab001,max(aae003) aae042, min(aae003) aae041,floor(aae003/100) aae001,sum(eac003) eac003,sum(aic020) aic020,sum(aae020) aae020,sum(aae021) aae021,sum(aae022) aae022,";
	sql+="sum(aae023) aae023,sum(aae024) aae024,sum(aae025) aae025,sum(aae026) aae026,sum(aae027) aae027,sum(aae028) aae028,sum(aae029) aae029,";
	sql+="sum(aae058) aae058 from ac43,ab01 where aae140 in('10','11') and ac43.aaz001=ab01.aaz001 and aae017='0'  and aac001="+document.all.aac001.value;
	sql+=" group by floor(aae003/100),aae140,aab001 order by floor(aae003/100)";
//	odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
	grid1=setGridValue("grid1");
}
function liulan(grid,rowIndex,event){
	var aae001=grid.store.data.itemAt(rowIndex).get("aae001");
	var aae140=grid.store.data.itemAt(rowIndex).get("aae140");
	var sql="select * from ac43 where aac001="+document.all.aac001.value+" and aae003>="+aae001+"01 and aae140='"+aae140+"' and aae003<="+aae001+"12 and aae017='0' ";
//		odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid2",{querySQL:sql,sqlType:"SQL"});
	showgrid2();
}
function getGrid4(){
	var sql="select * from ac43 where aac001="+document.all.aac001.value+" and aae017='0' and aae140 in('10','11') order by aae003,aae140";
	odin.loadPageGridWithQueryParams("grid4",{querySQL:sql,sqlType:"SQL"});
}

function adddiv3(){
	//alert();
	if(document.all.aae001.value==null||document.all.aae001.value==""){
	document.all.aae001.value='';
	//document.all.aab001.value=;
	//ccc.data.aae140=document.all.aae140.value;
	document.all.aae042.value="";
	document.all.aae041.value="";
	}else{
		document.all.aae001.value=document.all.aae001.value-1+2;
		aae001onchange();
	}
	document.all.aic020.value='';
	document.all.aae020.value="0";
	document.all.aae021.value="0";
	document.all.aae022.value="0";
	document.all.aae023.value="0";
	document.all.aae024.value="0";
	document.all.aae025.value="0";
	document.getElementById("div33").style.display="";
	//document.getElementById('g_div1').style.zIndex=3;
}
function aae001onchange(){
	document.all.aae042.value=document.all.aae001.value+"12";
	document.all.aae041.value=document.all.aae001.value+"01";
}
function adddiv33true(){
	
	var ccc=new Ext.data.Record({});
	ccc.data.check=true;
	ccc.data.aae001=document.all.aae001.value;
	ccc.data.aab001=document.all.aab001.value;
	ccc.data.aae140=document.all.aae140.value;
	ccc.data.aae042=document.all.aae042.value;
	ccc.data.aae041=document.all.aae041.value;
	ccc.data.aic020=document.all.aic020.value;
	ccc.data.aae020=document.all.aae020.value;
	ccc.data.aae021=document.all.aae021.value;
	ccc.data.aae022=document.all.aae022.value;
	ccc.data.aae023=document.all.aae023.value;
	ccc.data.aae024=document.all.aae024.value;
	ccc.data.aae025=document.all.aae025.value;
	Ext.getCmp("grid3").store.add(ccc);
	//document.getElementById("div33").style.display="";
	adddiv33flase();
}
function adddiv33flase(){
	document.getElementById("div33").style.display="none";
}
function addrowgrid3(){
	var ccc=new Ext.data.Record({});
	ccc.data.check=false;
	ccc.data.aae001='';
	ccc.data.aae042='';
	ccc.data.aae041='';
	ccc.data.aic020=0;
	ccc.data.aae020=0;
	ccc.data.aae021=0;
	ccc.data.aae022=0;
	ccc.data.aae023=0;
	ccc.data.aae024=0;
	ccc.data.aae025=0;
	Ext.getCmp("grid3").store.add(ccc);
}
function qiyefanzhang(){
	document.all.flag.value="1";
	xuanzhongcopy();
}
function shiyefanzhang(){
	document.all.flag.value="2";
	xuanzhongcopy();
}
function xuanzhongcopy(){
	var da=new Date();
	var flag=document.all.flag.value;
	if(aaaa5==3||aaaa3==0)
		grid3=setGridValue("grid3");
	grid5=new Array();
	for(var i=0;i<grid3.length;i++){
		if(grid3[i].check==false){
			continue;
		}
	 	var j=grid3[i].aae041;
		for(;j<=grid3[i].aae042;){
		var a={};
		var b={};
		a.check=true;
		a.aaz223=0;
		a.eaz058=0;
		a.eaz035=0;
		a.aaa027='330499';
		a.aae002=j;
		a.aae003=j;
		a.aaa115='1';
		a.aab003='2';
		a.aac001=document.all.aac001.value;
		a.aaz001=document.all.aaz001_10.value;
		a.aae140='10';
		a.eac002='0';
		a.eac003=1;
		a.aab001=grid3[i].aab001;
		a.aic020=grid3[i].aic020;
		a.aae020=(grid3[i].aic020*grid3[i].aae020).toFixed(2);
		if(flag=='2'&&grid3[i].aae001>2005){
			a.aae021=0;			
		}else {
			a.aae021=(grid3[i].aic020*grid3[i].aae021).toFixed(2);
		}
		
		a.aae024=(grid3[i].aic020*grid3[i].aae024).toFixed(2);		
		a.aae025=(grid3[i].aic020*grid3[i].aae025).toFixed(2);
		a.aae026=0;
		a.aae027=0;
		a.aae028=0;
		a.aae029=0;
		a.aae058=(grid3[i].aic020*grid3[i].aae022+grid3[i].aic020*grid3[i].aae020).toFixed(2);
		a.aae026=0;
		a.aab033='2';
        a.eac066=null;
	    a.aac013=null;
	    a.aaz157=document.all.aaz157_10.value;
	    a.aaz159=document.all.aaz159_10.value;
	    a.aaz289='1001';
	    a.aae017='0';
	    a.ezd001='00';
	    a.aaz308=0;
	    a.aae078='1';
	    a.aae079=j+"31";
	    a.aae300=null;
	    a.aaa121='A90110';
	    a.eaz137=null;
        grid5.push(a);
        b.check=true;
        if(grid3[i].aae140=='11'&&grid3[i].aae001>=1993&&grid3[i].aae001<=1996){
			a.aae023=4;
			a.aae022=4;
			b.aae023=4;
			b.aae022=4;
		}else{
			a.aae023=(grid3[i].aic020*grid3[i].aae023).toFixed(2);
			a.aae022=(grid3[i].aic020*grid3[i].aae022).toFixed(2);
			b.aae023=(grid3[i].aic020*grid3[i].aae023).toFixed(2);
			b.aae022=(grid3[i].aic020*grid3[i].aae022).toFixed(2);
		}
        b.aaz223=0;
        b.aab001=grid3[i].aab001;
		b.eaz058=0;
		b.eaz035=0;
		b.aaa027='330499';
		b.aae002=j;
		b.aae003=j;
		b.aab033='2';
		b.aaa115='1';
		b.aab003='2';
		b.aac001=document.all.aac001.value;
		b.aaz001=document.all.aaz001_11.value;
		b.aae140='11';
		b.eac002='0';
		b.eac003=1;
		b.aic020=grid3[i].aic020;
		b.aae020=(grid3[i].aic020*grid3[i].aae020).toFixed(2);
		b.aae021=(grid3[i].aic020*grid3[i].aae021).toFixed(2);
		//b.aae022=(grid3[i].aic020*grid3[i].aae022).toFixed(2);
		//b.aae023=(grid3[i].aic020*grid3[i].aae023).toFixed(2);
		b.aae024=(grid3[i].aic020*grid3[i].aae024).toFixed(2);
		b.aae025=(grid3[i].aic020*grid3[i].aae025).toFixed(2);
		b.aae026=0;
		b.aae027=0;
		b.aae028=0;
		b.aae029=0;
		b.aae058=(grid3[i].aic020*grid3[i].aae022+grid3[i].aic020*grid3[i].aae020).toFixed(2);
		b.aae026=0;
        b.eac066=null;
	    b.aac013=null;
	    b.aaz157=document.all.aaz157_11.value;
	    b.aaz159=document.all.aaz159_11.value;
	    b.aaz289='1101';
	    b.aae017='0';
	    b.ezd001='00';
	    b.aaz308=0;
	    b.aae078='1';
	    b.aae079=j+"31";
	    b.aae300=null;
	    b.aaa121='A90110';
	    b.eaz137=null;
        grid5.push(b);
		if(j%100==12){
			j+=89;
		}else{
			j++;
		}
		}
	}
	if(aaaa4==0||aaaa5==4)
		grid4=setGridValue("grid4");
	var biaoji=grid5.length;
	grid5.length=grid5.length+grid4.length*2;
	for(var h=0;h<grid4.length;h++){
	if(grid4[h].check==false){
			continue;
		}
	grid5[biaoji+2*h]={};
	grid5[biaoji+2*h+1]={};
		for(k in grid4[h]){
			if(grid4[h][k]!=null){
				grid5[biaoji+2*h][k]=grid4[h][k];
				}else{
				grid5[biaoji+2*h][k]='';
				}
			
		}
		for(k in grid4[h]){
			if(grid4[h][k]!=null){
				grid5[biaoji+2*h+1][k]=grid4[h][k];
			}else{
				grid5[biaoji+2*h+1][k]='';
			}
		}
		if(grid4[h].aae140=='11'){
			grid5[biaoji+2*h+1].aae140='10';
			grid5[biaoji+2*h+1].aaz001=document.all.aaz001_10.value;
			grid5[biaoji+2*h+1].aaz159=document.all.aaz159_10.value;
			grid5[biaoji+2*h+1].aaz157=document.all.aaz157_10.value;
			grid5[biaoji+2*h+1].aaz223="";
			
		}
		if(grid4[h].aae140=='10'){
			grid5[biaoji+2*h+1].aae140='11';
			grid5[biaoji+2*h+1].aaz001=document.all.aaz001_11.value;
			grid5[biaoji+2*h+1].aaz159=document.all.aaz159_11.value;
			grid5[biaoji+2*h+1].aaz157=document.all.aaz157_11.value;
			grid5[biaoji+2*h+1].aaz223="";
		}
		if(flag=='1'&&grid4[h].aae003>=200601){
				grid5[biaoji+2*h+1].aae021=0;
			}
	}
	aaaa6=1;
	for(var i = 0; i < grid5.length; i++) {
		    if(grid5[i] == null) {
		        grid5.splice(i,1);
		        i = i - 1;
		      }
		}
	showgrid5();
}
function opergrid3(){
	var gridItemStore=Ext.getCmp("grid3").store;	
	var flag=true;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('aae001')==null||gridItemStore.data.itemAt(i).get('aae001')==0){
			flag=false;
			}
		if(gridItemStore.data.itemAt(i).get('aae041')!=null&&gridItemStore.data.itemAt(i).get('aae041')!=0
			&&gridItemStore.data.itemAt(i).get('aae042')!=null&&gridItemStore.data.itemAt(i).get('aae042')!=0
		){
			for(var j=0;j<gird4.length;j++){
				if(gird[j].aae003<=gridItemStore.data.itemAt(i).get('aae042')
				&&gird[j].aae003>=gridItemStore.data.itemAt(i).get('aae041')){
					alert("存在该时间段明细");
					return;
			}
		}
		}
	}
	if(flag){
		addrowgrid3();
	}
}
function showgrid1(){
	document.getElementById('g_div1').style.zIndex=2;
	document.getElementById('g_div2').style.zIndex=1;
	document.getElementById('g_div3').style.zIndex=1;
	document.getElementById('g_div4').style.zIndex=1;
	document.getElementById('g_div5').style.zIndex=1;
	if(aaaa1==0){
		getGrid1();				
	}else{
		resetGridValue("grid1",grid1);		
	}
	if(aaaa4==0&&aaaa5==4){
		grid4=setGridValue2("grid4");
		aaaa4=1;
	}
	if(aaaa2==0&&aaaa5==2){
		grid2=setGridValue2("grid2");
		aaaa2=1;
	}
	if(aaaa3==0&&aaaa5==3){
		grid3=setGridValue2("grid3");
		aaaa3=1;
	}
	if(aaaa6==1&&aaaa5==5){
		grid5=setGridValue2("grid5");
	}
	aaaa5=1;
}
function showgrid2(){
	document.getElementById('g_div1').style.zIndex=1;
	document.getElementById('g_div2').style.zIndex=2;
	document.getElementById('g_div3').style.zIndex=1;
	document.getElementById('g_div4').style.zIndex=1;
	document.getElementById('g_div5').style.zIndex=1;
	if(aaaa2==0){
		resetGridValue("grid2",grid2);		
	}
	if(aaaa1==0&&aaaa5==1){
		grid1=setGridValue2("grid1");
		aaaa1=1;
	}
	if(aaaa4==0&&aaaa5==4){
		grid4=setGridValue2("grid4");
		aaaa4=1;
	}
	if(aaaa3==0&&aaaa5==3){
		grid3=setGridValue2("grid3");
		aaaa3=1;
	}
	if(aaaa6==1&&aaaa5==5){
		grid5=setGridValue2("grid5");
	}
	aaaa5=2;
}
function showgrid3(){
setgrid3();
	document.getElementById('g_div1').style.zIndex=1;
	document.getElementById('g_div2').style.zIndex=1;
	document.getElementById('g_div3').style.zIndex=2;
	document.getElementById('g_div4').style.zIndex=1;
	document.getElementById('g_div5').style.zIndex=1;
	if(aaaa3==1){
		resetGridValue("grid3",grid3);		
	}
	if(aaaa1==0&&aaaa5==1){
	
		grid1=setGridValue2("grid1");
		aaaa1=1;
	}
	if(aaaa2==0&&aaaa5==2){
		grid2=setGridValue2("grid2");
		aaaa2=1;
	}
	if(aaaa4==0&&aaaa5==4){
		grid4=setGridValue2("grid4");
		aaaa4=1;
	}
	if(aaaa6==1&&aaaa5==5){
		grid5=setGridValue2("grid5");
	}
	aaaa5=3;
}

function showgrid4(){
	document.getElementById('g_div1').style.zIndex=1;
	document.getElementById('g_div2').style.zIndex=1;
	document.getElementById('g_div3').style.zIndex=1;
	document.getElementById('g_div4').style.zIndex=2;
	document.getElementById('g_div5').style.zIndex=1;
	
	if(aaaa4==0){
		getGrid4();		
	}else{
		resetGridValue("grid4",grid4);		
	}
	if(aaaa1==0&&aaaa5==1){
		grid1=setGridValue2("grid1");
		aaaa1=1;
	}
	if(aaaa2==0&&aaaa5==2){
		grid2=setGridValue2("grid2");
		aaaa2=1;
	}
	if(aaaa3==0&&aaaa5==3){
		grid3=setGridValue2("grid3");
		aaaa3=1;
	}
	if(aaaa6==1&&aaaa5==5){
		grid5=setGridValue2("grid5");
	}
	aaaa5=4;
}
function showgrid5(){
	document.getElementById('g_div1').style.zIndex=1;
	document.getElementById('g_div2').style.zIndex=1;
	document.getElementById('g_div3').style.zIndex=1;
	document.getElementById('g_div4').style.zIndex=1;
	document.getElementById('g_div5').style.zIndex=2;
		
	if(aaaa4==0&&aaaa5==4){
		grid4=setGridValue2("grid4");
		aaaa4=1;
	}
	if(aaaa1==0&&aaaa5==1){
		grid1=setGridValue2("grid1");
		aaaa1=1;
	}
	if(aaaa2==0&&aaaa5==2){
		grid2=setGridValue2("grid2");
		aaaa2=1;
	}
	if(aaaa3==0&&aaaa5==3){
		grid3=setGridValue2("grid3");
		aaaa3=1;
	}
	if(aaaa6==1){
		resetGridValue("grid5",grid5);
	}
	aaaa5=5;
}
function shujuchucun(){
	
}
function resetGridValue(aa,bb){
	var gridItemStore=Ext.getCmp(aa).store;
	gridItemStore.removeAll();
	var grid = Array(bb.length);
	for (var i=0;i<bb.length;i++){
		grid[i]= new Ext.data.Record({});
		for (k in bb[i]){
			grid[i].data[k]=bb[i][k];
		}
	}
	gridItemStore.add(grid);
}

function setgrid3(){
	var gridItemStore=Ext.getCmp("grid1").store;
	var gridItemStore2=Ext.getCmp("grid3").store;
	var listData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get("check")){
			listData[j]=new Ext.data.Record({});
			listData[j].data.check=true;
			listData[j].data.aae001=gridItemStore.data.itemAt(i).get("aae001");
			listData[j].data.aae140=gridItemStore.data.itemAt(i).get("aae140");
			listData[j].data.aab001=gridItemStore.data.itemAt(i).get("aab001");
			listData[j].data.aae042=gridItemStore.data.itemAt(i).get("aae042");
			listData[j].data.aae041=gridItemStore.data.itemAt(i).get("aae041");
			listData[j].data.aic020=(gridItemStore.data.itemAt(i).get("aic020")/gridItemStore.data.itemAt(i).get("eac003")).toFixed(2);
			if(gridItemStore.data.itemAt(i).get("aae001")>=1993&&gridItemStore.data.itemAt(i).get("aae001")<=1996&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0;
				listData[j].data.aae021=0;
				listData[j].data.aae022=(4*gridItemStore.data.itemAt(i).get("eac003")/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);
				listData[j].data.aae023=(4*gridItemStore.data.itemAt(i).get("eac003")/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);				
			}else if(gridItemStore.data.itemAt(i).get("aae001")==1997&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0;
				listData[j].data.aae021=0;
				listData[j].data.aae022=0.02;
				listData[j].data.aae023=0.02;
			}else if(gridItemStore.data.itemAt(i).get("aae001")>=1998&&gridItemStore.data.itemAt(i).get("aae001")<=2003&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.09;
				listData[j].data.aae022=0.02;
				listData[j].data.aae023=0.02;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==2004&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0.24;
				listData[j].data.aae021=0.07;
				listData[j].data.aae022=0.04;
				listData[j].data.aae023=0.04;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==2005&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0.22;
				listData[j].data.aae021=0.05;
				listData[j].data.aae022=0.06;
				listData[j].data.aae023=0.06;
			}else{ 
				listData[j].data.aae020=(gridItemStore.data.itemAt(i).get("aae020")/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);
				listData[j].data.aae021=(gridItemStore.data.itemAt(i).get("aae021")/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);
				listData[j].data.aae022=(gridItemStore.data.itemAt(i).get("aae022")/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);
				listData[j].data.aae023=(gridItemStore.data.itemAt(i).get("aae023")/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);
				}
			
			listData[j].data.aae024=(gridItemStore.data.itemAt(i).get("aae024")/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);
			listData[j].data.aae025=(gridItemStore.data.itemAt(i).get("aae025")/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);			
		j++;
		}
	}
	//gridItemStore2.removeAll();
	if(gridItemStore.data.length>0){
	gridItemStore2.add(listData);
	}
}

function setgrid3_jshz(){
	var gridItemStore=Ext.getCmp("grid3").store;
	var listData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get("check")){
			listData[j]=new Ext.data.Record({});
			listData[j].data.check=true;
			listData[j].data.aae001=gridItemStore.data.itemAt(i).get("aae001");
			listData[j].data.aae140=gridItemStore.data.itemAt(i).get("aae140");
			listData[j].data.aab001=gridItemStore.data.itemAt(i).get("aab001");
			listData[j].data.aae042=gridItemStore.data.itemAt(i).get("aae042");
			listData[j].data.aae041=gridItemStore.data.itemAt(i).get("aae041");
			listData[j].data.aic020=gridItemStore.data.itemAt(i).get("aic020");
			if(gridItemStore.data.itemAt(i).get("aae001")>=1993&&gridItemStore.data.itemAt(i).get("aae001")<=1996&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0;
				listData[j].data.aae021=0;
				listData[j].data.aae022=(4/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);
				listData[j].data.aae023=(4/gridItemStore.data.itemAt(i).get("aic020")).toFixed(4);				
			}else if(gridItemStore.data.itemAt(i).get("aae001")==1997&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0;
				listData[j].data.aae021=0;
				listData[j].data.aae022=0.02;
				listData[j].data.aae023=0.02;
			}else if(gridItemStore.data.itemAt(i).get("aae001")>=1998&&gridItemStore.data.itemAt(i).get("aae001")<=2003&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.09;
				listData[j].data.aae022=0.02;
				listData[j].data.aae023=0.02;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==2004&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0.24;
				listData[j].data.aae021=0.07;
				listData[j].data.aae022=0.04;
				listData[j].data.aae023=0.04;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==2005&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0.22;
				listData[j].data.aae021=0.05;
				listData[j].data.aae022=0.06;
				listData[j].data.aae023=0.06;
			}else if(gridItemStore.data.itemAt(i).get("aae001")>2005&&gridItemStore.data.itemAt(i).get("aae140")=="11"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.03;
				listData[j].data.aae022=0.08;
				listData[j].data.aae023=0.08;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==1996&&gridItemStore.data.itemAt(i).get("aae140")=="10"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.0;
				listData[j].data.aae022=0.035;
				listData[j].data.aae023=0.035;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==1997&&gridItemStore.data.itemAt(i).get("aae140")=="10"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.0;
				listData[j].data.aae022=0.04;
				listData[j].data.aae023=0.04;
			}else if(gridItemStore.data.itemAt(i).get("aae001")>=1998&&gridItemStore.data.itemAt(i).get("aae001")<=1999&&gridItemStore.data.itemAt(i).get("aae140")=="10"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.07;
				listData[j].data.aae022=0.04;
				listData[j].data.aae023=0.04;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==2000&&gridItemStore.data.itemAt(i).get("aae140")=="10"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.06;
				listData[j].data.aae022=0.05;
				listData[j].data.aae023=0.05;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==2001&&gridItemStore.data.itemAt(i).get("aae140")=="10"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.06;
				listData[j].data.aae022=0.05;
				listData[j].data.aae023=0.05;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==2002&&gridItemStore.data.itemAt(i).get("aae140")=="10"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.05;
				listData[j].data.aae022=0.06;
				listData[j].data.aae023=0.06;
			}else if((gridItemStore.data.itemAt(i).get("aae001")==2003||gridItemStore.data.itemAt(i).get("aae001")==2004)&&gridItemStore.data.itemAt(i).get("aae140")=="10"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.04;
				listData[j].data.aae022=0.07;
				listData[j].data.aae023=0.07;
			}else if(gridItemStore.data.itemAt(i).get("aae001")==2005&&gridItemStore.data.itemAt(i).get("aae140")=="10"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.03;
				listData[j].data.aae022=0.08;
				listData[j].data.aae023=0.08;
			}else if(gridItemStore.data.itemAt(i).get("aae001")>=2006&&gridItemStore.data.itemAt(i).get("aae001")<=2008&&gridItemStore.data.itemAt(i).get("aae140")=="10"){
				listData[j].data.aae020=0.2;
				listData[j].data.aae021=0.00;
				listData[j].data.aae022=0.08;
				listData[j].data.aae023=0.08;
			}else{ 
				listData[j].data.aae020=gridItemStore.data.itemAt(i).get("aae020");
				listData[j].data.aae021=gridItemStore.data.itemAt(i).get("aae021");
				listData[j].data.aae022=gridItemStore.data.itemAt(i).get("aae022");
				listData[j].data.aae023=gridItemStore.data.itemAt(i).get("aae023");
				}
			
			listData[j].data.aae024=gridItemStore.data.itemAt(i).get("aae024");
			listData[j].data.aae025=gridItemStore.data.itemAt(i).get("aae025");			
		j++;
		}
	}
	gridItemStore.removeAll();
	gridItemStore.add(listData);
}


function setGridValue(aa){
	var gridItemStore=Ext.getCmp(aa).store;
	var j=0;
	var bb=new Array(gridItemStore.data.length);
	for(var i=0;i<gridItemStore.data.length;i++){
		bb[j]={};
		for(k in gridItemStore.data.itemAt(i).data){
			bb[j][k]=gridItemStore.data.itemAt(i).data[k];
		}
		j++;
	}
	return bb;
}
function setGridValue2(aa){
	var gridItemStore=Ext.getCmp(aa).store;
	var j=0;
	var bb=new Array(gridItemStore.data.length);
	for(var i=0;i<gridItemStore.data.length;i++){
		bb[j]={};
		for(k in gridItemStore.data.itemAt(i).data){
			bb[j][k]=gridItemStore.data.itemAt(i).data[k];
		}
		j++;
	}
	gridItemStore.removeAll();
	return bb;
}



























