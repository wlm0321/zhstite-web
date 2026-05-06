/**
 * 排号系统业务实时监控
 * @author 周兆巍
 *
 */
	var ms = 20000;	//10000毫秒
	function perSecond()
	{
		if(document.all.jklx.value=='1'){
			ms -= 1000;
			if(ms==0){
				query()
				ms=20000;
			}
			document.getElementById('show').innerHTML = ms / 1000;
		}
		if(document.all.jklx.value=='2'){
			ms -= 1000;
			if(ms==0){
				query2()
				ms=20000;
			}
			document.getElementById('show2').innerHTML = ms / 1000;
		}		
		if(document.all.jklx.value=='3'){
			ms -= 1000;
			if(ms==0){
				query3()
				ms=20000;
			}
			document.getElementById('show3').innerHTML = ms / 1000;
		}			
	}
	setInterval("perSecond()", 1000);

    ////////////////////////定时10秒钟刷新/////////////////////////////////////
	function query2(){
        odin.reset();
	}
	
	function query(){
		getCollectivityOperationInfo(getCollectivityOperationInfoSuccess,failfun,true,true);
	}
	
	function query3(){
		odin.reset();
	}
	
	function getCollectivityOperationInfoSuccess(response){
		document.getElementById("lhzrs").innerText=response.data.lhzrs; //领号总人数
		document.getElementById("yjfwrs").innerText=response.data.yjfwrs;//已经服务人数 
		document.getElementById("zzdhrs").innerText=response.data.zzdhrs; //正在等候人数
		document.getElementById("yjfwrs2").innerText=response.data.yjfwrs;//已经服务人数 
		document.getElementById("zzdhrs2").innerText=response.data.zzdhrs; //正在等候人数
		document.getElementById("lhzrs2").innerText=response.data.lhzrs; //领号总人数
		document.getElementById("lhzrs3").innerText=response.data.lhzrs; //领号总人数
		document.getElementById("dhzssj").innerText=response.data.dhzssj; //等候最少时间
		document.getElementById("dhzcsj").innerText=response.data.dhzcsj; //等候最长时间
		document.getElementById("pjdhsj").innerText=response.data.pjdhsj; //大厅顾客平均等候时长
        document.getElementById("img1").style.width=response.data.yjfwrsbl;//大厅已经服务人数比例
		document.getElementById("img2").style.width=response.data.zzdhrsbl;//正在等候人数比例
		document.getElementById("img3").style.width=response.data.pjdhsjbl;//大厅已经服务人数比例
        document.getElementById("yjfwrsbl").innerText=response.data.yjfwrsbl;//大厅已经服务人数比例
		document.getElementById("zzdhrsbl").innerText=response.data.zzdhrsbl;//正在等候人数比例
		document.getElementById("pjdhsjbl").innerText=response.data.pjdhsjbl;//大厅已经服务人数比例		
	}
	
	function failfun(){
		odin.showErrorMessage(response);
		return false;
	}
	
	/////////////////////更换监控类型////////////////////////////
	function changeJklx(){
		var jklx=document.all.jklx.value;
    	if(jklx=='1'){
    	   document.getElementById("waitque").style.display="";  
    	   document.getElementById("groupset").style.display="none";
    	   document.getElementById("userset").style.display="none";	   
    	   query(); 
    	}
    	if(jklx=='2'){
    	   document.getElementById("waitque").style.display="none";  
    	   document.getElementById("groupset").style.display=""; 
    	   document.getElementById("userset").style.display="none";	   		
    	}
    	if(jklx=='3'){
    	   document.getElementById("waitque").style.display="none";  
    	   document.getElementById("groupset").style.display="none"; 
    	   document.getElementById("userset").style.display="";	   		
    	} 
        changeOperationInfo(jklx,changeOperationInfoSuccess,failfun,true,true);  
	}
	
	function changeOperationInfoSuccess(response){
		
	}

